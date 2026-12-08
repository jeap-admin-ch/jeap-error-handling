package ch.admin.bit.jeap.errorhandling.infrastructure.kafka;

import ch.admin.bit.jeap.domainevent.avro.AvroDomainEventIdentity;
import ch.admin.bit.jeap.domainevent.avro.AvroDomainEventPublisher;
import ch.admin.bit.jeap.domainevent.avro.AvroDomainEventType;
import ch.admin.bit.jeap.errorhandling.ErrorHandlingITBase;
import ch.admin.bit.jeap.errorhandling.event.test.TestEvent;
import ch.admin.bit.jeap.errorhandling.event.test.TestPayload;
import ch.admin.bit.jeap.errorhandling.event.test.TestReferences;
import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerException;
import ch.admin.bit.jeap.messaging.avro.errorevent.MessageHandlerExceptionInformation;
import ch.admin.bit.jeap.messaging.avro.errorevent.MessageProcessingFailedEvent;
import ch.admin.bit.jeap.messaging.avro.errorevent.MessageProcessingFailedEventBuilder;
import ch.admin.bit.jeap.messaging.kafka.properties.KafkaProperties;
import ch.admin.bit.jeap.messaging.kafka.serde.confluent.CustomKafkaAvroSerializer;
import ch.qos.logback.classic.Level;
import ch.qos.logback.classic.Logger;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.read.ListAppender;
import io.micrometer.core.instrument.MeterRegistry;
import org.apache.kafka.clients.admin.Admin;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.OffsetAndMetadata;
import org.apache.kafka.common.TopicPartition;
import org.junit.jupiter.api.Test;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.Instant;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;
import static org.awaitility.Awaitility.await;

class DeadLetterTopicMetricsIT extends ErrorHandlingITBase {

    @Autowired
    private DeadLetterTopicMetrics deadLetterTopicMetrics;

    @Autowired
    private MeterRegistry meterRegistry;

    @Test
    void refresh_messagesPendingOnDeadLetterTopic_countsPendingMessagesAndReflectsReactivation() throws Exception {
        // baseline instead of an assumed zero: other tests sharing the embedded broker may have left pending
        // messages or committed progress on the dead letter topic
        long baseline = refreshAndGetPendingCount();

        sendSync(DEAD_LETTER_TOPIC, createMessageProcessingFailedEvent());
        sendSync(DEAD_LETTER_TOPIC, createMessageProcessingFailedEvent());

        assertThat(refreshAndGetPendingCount()).isEqualTo(baseline + 2);
        assertThat(meterRegistry.get(DeadLetterTopicMetrics.PENDING_MESSAGES_GAUGE_METRIC).gauge().value())
                .isEqualTo(baseline + 2);

        // reactivating the pending messages triggers an immediate refresh, without waiting for the next
        // scheduled run
        kafkaDeadLetterBatchConsumerProducer.consumeAndProduce(2);

        await("the pending message count reflects the reactivation").atMost(FORTY_SECONDS)
                .until(() -> deadLetterTopicMetrics.getPendingMessageCount() == baseline);
        assertThat(meterRegistry.get(DeadLetterTopicMetrics.PENDING_MESSAGES_GAUGE_METRIC).gauge().value())
                .isEqualTo(baseline);
        assertThat(refreshAndGetPendingCount()).isEqualTo(baseline);
    }

    private long refreshAndGetPendingCount() throws Exception {
        Logger logger = (Logger) LoggerFactory.getLogger("org.apache.kafka.clients.consumer.internals.OffsetFetcherUtils");
        Level previousLevel = logger.getLevel();
        logger.setLevel(Level.DEBUG);
        ListAppender<ILoggingEvent> appender = new ListAppender<>();
        appender.start();
        logger.addAppender(appender);
        try (Admin admin = Admin.create(kafkaConfiguration.adminConfig(KafkaProperties.DEFAULT_CLUSTER))) {
            Map<TopicPartition, OffsetAndMetadata> offsetsBefore = deadLetterOffsets(admin);
            deadLetterTopicMetrics.refresh();
            assertThat(deadLetterOffsets(admin)).isEqualTo(offsetsBefore);
            assertThat(appender.list)
                    .extracting(ILoggingEvent::getFormattedMessage)
                    .noneMatch(message -> message.contains("no longer assigned") && message.contains(DEAD_LETTER_TOPIC));
            return deadLetterTopicMetrics.getPendingMessageCount();
        } finally {
            logger.setLevel(previousLevel);
            logger.detachAppender(appender);
            appender.stop();
        }
    }

    private Map<TopicPartition, OffsetAndMetadata> deadLetterOffsets(Admin admin) throws Exception {
        String groupId = (String) kafkaConfiguration.consumerConfig(KafkaProperties.DEFAULT_CLUSTER)
                .get(ConsumerConfig.GROUP_ID_CONFIG);
        return admin.listConsumerGroupOffsets(groupId).partitionsToOffsetAndMetadata().get(15, TimeUnit.SECONDS)
                .entrySet().stream()
                .filter(entry -> entry.getKey().topic().equals(DEAD_LETTER_TOPIC))
                .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
    }

    private MessageProcessingFailedEvent createMessageProcessingFailedEvent() {
        try (CustomKafkaAvroSerializer avroSerializer = new CustomKafkaAvroSerializer()) {
            avroSerializer.configure(kafkaConfiguration.consumerConfig(KafkaProperties.DEFAULT_CLUSTER), false);
            TestEvent domainEvent = createTestEvent();
            domainEvent.setSerializedMessage(avroSerializer.serialize("Topic", domainEvent));
            ConsumerRecord<?, ?> originalMessage = new ConsumerRecord<>("Topic", 1, 1, null, domainEvent);

            MessageHandlerException eventHandleException = MessageHandlerException.builder()
                    .description("description")
                    .errorCode(MessageHandlerExceptionInformation.StandardErrorCodes.UNKNOWN_EXCEPTION.name())
                    .temporality(MessageHandlerExceptionInformation.Temporality.UNKNOWN)
                    .build();

            return MessageProcessingFailedEventBuilder.create()
                    .eventHandleException(eventHandleException)
                    .serviceName("service")
                    .systemName("system")
                    .originalMessage(originalMessage, null)
                    .build();
        }
    }

    private static TestEvent createTestEvent() {
        return TestEvent.newBuilder()
                .setType(AvroDomainEventType.newBuilder()
                        .setName("TestEvent")
                        .setVersion("1")
                        .build())
                .setReferences(TestReferences.newBuilder().build())
                .setDomainEventVersion("1.0.0")
                .setIdentity(AvroDomainEventIdentity.newBuilder()
                        .setEventId(UUID.randomUUID().toString())
                        .setIdempotenceId(UUID.randomUUID().toString())
                        .setCreated(Instant.now())
                        .build())
                .setPayload(TestPayload.newBuilder()
                        .setMessage("messagePayload")
                        .build())
                .setPublisher(AvroDomainEventPublisher.newBuilder()
                        .setSystem("TEST")
                        .setService("test-service")
                        .build())
                .build();
    }
}
