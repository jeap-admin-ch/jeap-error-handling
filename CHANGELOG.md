# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), and this project adheres
to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [30.2.0] - 2026-12-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.6.1 → 44.7.0 (minor)

## [30.1.2] - 2026-12-31

### Changed
- Maven wrapper: use the script-only wrapper of maven-wrapper 3.4.0 without the `maven-wrapper.jar`

## [30.1.1] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.6.0 → 44.6.1 (patch)

## [30.1.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.5.0 → 44.6.0 (minor)

## [30.0.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.2.0 → 44.5.0 (minor)
- **ts-jest**: 29.4.15 → 29.4.16 (patch)
- **jest-preset-angular**: 17.0.3 → 18.0.0 (major)
- **fast-deep-equal**: 3.1.3 → 3.1.5 (patch)
- **ajv**: 8.20.0 → 8.21.0 (minor)

## [29.1.0] - 2026-12-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.1.0 → 44.2.0 (minor)
- **sass**: 2.2.0 → 2.3.0 (minor)

## [29.0.0] - 2026-12-22

### Dependencies
- **com.microsoft.playwright:playwright**: 1.66.0 → 1.66.1 (patch)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.4.0 → 44.1.0 (major)

## [28.0.0] - 2026-12-20

### Dependencies
- **com.microsoft.playwright:playwright**: 1.65.2 → 1.66.0 (minor)
- **sass**: 1.109.0 → 2.1.0 (major)

## [27.3.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.3.0 → 43.4.0 (minor)

## [27.2.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.1.0 → 43.3.0 (minor)

## [27.1.0] - 2026-12-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.0.0 → 43.1.0 (minor)
- **@angular-devkit/build-angular**: 21.2.32 → 21.2.33 (patch)

## [27.0.0] - 2026-12-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.7.0 → 43.0.0 (major)

### Changed
- The transactional outbox (jeap-messaging-outbox 19) always stores message headers, so the property
  `jeap.messaging.transactional-outbox.headers-enabled` was removed. Retry and discard commands always carry the target headers.

## [26.4.0] - 2026-12-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.6.0 → 42.7.0 (minor)
- **zone.js**: 0.16.3 → 0.16.4 (patch)
- **simple-git**: 4.2.1 → 4.3.0 (minor)
- **sass**: 1.108.2 → 1.109.0 (minor)
- **node-gyp**: 13.1.0 → 13.2.0 (minor)
- **@quadrel-enterprise-ui/auth**: 21.2.0 → 21.3.1 (minor)

## [26.3.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.5.0 → 42.6.0 (minor)
- **simple-git**: 4.2.0 → 4.2.1 (patch)
- **@angular-devkit/build-angular**: 21.2.30 → 21.2.32 (patch)

## [26.2.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.2.0 → 42.5.0 (minor)
- **simple-git**: 4.1.0 → 4.2.0 (minor)

## [26.1.1] - 2026-12-08

### Fixed
- Avoid misleading Kafka watermark messages when refreshing the dead letter message count.

## [26.1.0] - 2026-12-06

### Dependencies
- **com.microsoft.playwright:playwright**: 1.65.1 → 1.65.2 (patch)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.0.0 → 42.2.0 (minor)

## [26.0.0] - 2026-12-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.46.0 → 42.0.0 (major)

## [25.24.1] - 2026-12-03

### Changed
- Update transitive parse5 to 8.1.1 to fix SNYK-JS-PARSE5-22742152.

## [25.24.0] - 2026-12-02

### Dependencies
- **org.codehaus.mojo:exec-maven-plugin**: 3.7.0 → 3.8.0 (minor)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.45.1 → 41.46.0 (minor)

## [25.23.0] - 2026-12-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.44.0 → 41.45.1 (minor)
- **fast-uri**: 4.2.3 → 4.2.4 (patch)

## [25.22.0] - 2026-11-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.42.0 → 41.44.0 (minor)

## [25.21.0] - 2026-11-25

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.41.0 → 41.42.0 (minor)

## [25.20.0] - 2026-11-22

### Dependencies
- **com.microsoft.playwright:playwright**: 1.65.0 → 1.65.1 (patch)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.39.0 → 41.41.0 (minor)
- **simple-git**: 4.0.2 → 4.1.0 (minor)

## [25.19.1] - 2026-11-18

### Dependencies
- **@angular-devkit/build-angular**: 21.2.29 → 21.2.30 (patch)

## [25.19.0] - 2026-11-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.37.0 → 41.39.0 (minor)

## [25.18.0] - 2026-11-15

### Dependencies
- **org.codehaus.mojo:exec-maven-plugin**: 3.6.4 → 3.7.0 (minor)
- **com.microsoft.playwright:playwright**: 1.64.0 → 1.65.0 (minor)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.36.0 → 41.37.0 (minor)
- **sass**: 1.108.1 → 1.108.2 (patch)

## [25.17.0] - 2026-11-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.34.0 → 41.36.0 (minor)
- **sass**: 1.108.0 → 1.108.1 (patch)
- **commander**: 15.0.0 → 15.1.0 (minor)

## [25.16.0] - 2026-11-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.1 → 41.34.0 (minor)

## [25.15.0] - 2026-11-06

### Changed

- Update Quadrel Auth to 21.2.0 and align the Angular 21 authentication dependencies without legacy peer resolution.

## [25.14.0] - 2026-11-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.0 → 41.29.1 (patch)
- **tslib**: 2.8.1 → 2.9.1 (minor)
- **sass**: 1.107.0 → 1.107.1 (patch)

## [25.13.0] - 2026-10-28

### Dependencies
- **sass**: 1.106.1 → 1.107.0 (minor)

## [25.12.0] - 2026-10-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.27.0 → 41.29.0 (minor)

## [25.11.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.25.0 → 41.27.0 (minor)

## [25.10.0] - 2026-10-27

### Added
- The number of messages pending on the dead letter topic is now shown in the UI (on the *Reactivate dead
  letter messages* navigation entry), polled periodically and refreshed immediately after a reactivation.
  New endpoint `GET /api/deadletter/count`, metric `eh_deadletter_pending_messages`, and property
  `jeap.errorhandling.dead-letter-count.updateFrequencyMillis`.
- A daily job (`DeadLetterOffsetKeepAlive`) commits the dead letter reactivation's consumer group offsets again so
  the broker does not expire them after `offsets.retention.minutes` while no reactivation runs. Properties
  `jeap.errorhandling.dead-letter-offset-keep-alive.enabled`, `.interval`, `.check-interval` and `.initial-delay`.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.23.0 → 41.25.0 (minor)

## [25.9.1] - 2026-10-25

### Dependencies
- **sass**: 1.106.0 → 1.106.1 (patch)

## [25.9.0] - 2026-10-21

### Dependencies
- **com.microsoft.playwright:playwright**: 1.63.0 → 1.64.0 (minor)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.21.0 → 41.23.0 (minor)
- **sass**: 1.105.2 → 1.106.0 (minor)
- **fast-uri**: 4.2.2 → 4.2.3 (patch)

## [25.8.2] - 2026-10-19

### Changed
- Refactor dead letter reactivation to reduce cognitive complexity and satisfy Sonar rules without changing behavior.

## [25.8.1] - 2026-10-19

### Fixed
- Dead letter reactivation stops when partitions with pending commits are lost, preventing stale offsets from
  overwriting another consumer's progress.
- Dead letter reactivation is much faster: one consumer and producer per run instead of per batch of 50 messages,
  so the error event listener is only rebalanced twice per run (5000 messages in about 2 s instead of minutes).
- Dead letter reactivation commits its progress only after the error topic has acknowledged the forwarded messages,
  so messages are no longer lost when publishing fails.
- Dead letter reactivation no longer stops early on an empty poll and no longer forwards messages that arrived on
  the dead letter topic during the run.
- Validation message of the reactivation endpoint now states the valid range of 1 to 100000.

### Added
- Start, progress and summary logs as well as the metrics `eh_deadletter_reactivated_messages` and
  `eh_deadletter_reactivation_runs` for dead letter reactivation runs, and the properties
  `jeap.errorhandling.dead-letter-reactivation.max-poll-records` and `idle-timeout`.

## [25.8.0] - 2026-10-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.20.0 → 41.21.0 (minor)
- **ts-jest**: 29.4.14 → 29.4.15 (patch)
- **sass**: 1.105.1 → 1.105.2 (patch)

## [25.7.0] - 2026-10-14

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.19.0 → 41.20.0 (minor)
- **jest-preset-angular**: 17.0.2 → 17.0.3 (patch)

## [25.6.1] - 2026-10-13

### Changed
- Consolidate service documentation, including failure flows, data models, UI illustrations and integration guidance, and link shared references.

## [25.6.0] - 2026-10-12

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.18.1 → 41.19.0 (minor)

## [25.5.0] - 2026-10-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.17.1 → 41.18.1 (minor)
- **fast-uri**: 4.2.1 → 4.2.2 (patch)

## [25.4.0] - 2026-10-07

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.14.0 → 41.17.1 (minor)
- **jest-preset-angular**: 17.0.1 → 17.0.2 (patch)

## [25.3.1] - 2026-10-06

### Dependencies
- **source-map-js**: 1.2.1 → 1.2.2 (patch, transitive) to fix security vulnerability CVE-2026-93749

## [25.3.0] - 2026-10-02

### Dependencies
- **node-gyp**: 13.0.2 → 13.1.0 (minor)

## [25.2.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.13.0 → 41.14.0 (minor)

## [25.1.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.10.0 → 41.13.0 (minor)
- **sass**: 1.105.0 → 1.105.1 (patch)
- **@types/ws**: 8.18.1 → 8.18.2 (patch)

## [25.0.0] - 2026-09-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.9.0 → 41.10.0 (minor)
- **ts-jest**: 29.4.13 → 29.4.14 (patch)
- **simple-git**: 3.36.0 → 4.0.2 (major)
- **jest-preset-angular**: 17.0.0 → 17.0.1 (patch)

## [24.6.0] - 2026-09-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.7.0 → 41.9.0 (minor)
- **ts-jest**: 29.4.12 → 29.4.13 (patch)
- **sass**: 1.104.1 → 1.105.0 (minor)

## [24.5.0] - 2026-09-20

### Dependencies
- **jest-environment-jsdom**: 30.5.1 → 30.5.2 (patch)
- **jest**: 30.5.1 → 30.5.2 (patch)
- **fast-uri**: 4.1.5 → 4.2.1 (minor)

## [24.4.0] - 2026-09-17

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.5.1 → 41.7.0 (minor)

## [24.3.1] - 2026-09-17

### Removed
- Removed the explicit version on `io.rest-assured:spring-mock-mvc`: it used the parent's own `${rest-assured.version}` for an artifact `jeap-internal-spring-boot-parent` already manages.

## [24.3.0] - 2026-09-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.3.0 → 41.5.1 (minor)

## [24.2.1] - 2026-09-16

### Fixed
- Sanitize Modulith error text for PostgreSQL and tolerate unavailable trace context during ingestion.

## [24.2.0] - 2026-09-15

### Dependencies
- **com.microsoft.playwright:playwright**: 1.62.0 → 1.63.0 (minor)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.1.0 → 41.3.0 (minor)
- **fast-uri**: 4.1.4 → 4.1.5 (patch)

## [24.1.1] - 2026-09-15

### Changed
- Resolve restricted-identifier findings in the Modulith integration tests.

## [24.1.0] - 2026-09-14

### Added
- Durable target-service headers are enabled by default on Modulith retry/discard commands using outbox header storage.
- Additive Flyway migration for `deferred_message_header`; existing Kafka resend behavior is unchanged.

## [24.0.0] - 2026-09-13

### Dependencies
- **org.codehaus.mojo:exec-maven-plugin**: 3.6.3 → 3.6.4 (patch)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.11.0 → 41.1.0 (major)
- **sass**: 1.104.0 → 1.104.1 (patch)

## [23.4.0] - 2026-09-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.9.2 → 40.11.0 (minor)

## [23.3.1] - 2026-09-08

### Changed
- Document that framework-owned Modulith transport messages require topic configuration but no EHS instance
  contracts, including the command-topic provisioning and access requirements. Clarify that the source microservice
  requires retry/discard consumer contracts, checked by the enabled starter at startup.

## [23.3.0] - 2026-09-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.8.0 → 40.9.2 (minor)
- **sass**: 1.103.1 → 1.104.0 (minor)

## [23.2.0] - 2026-09-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.7.0 → 40.8.0 (minor)

## [23.1.0] - 2026-09-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.1 → 40.7.0 (minor)
- **zone.js**: 0.16.2 → 0.16.3 (patch)
- **jest-environment-jsdom**: 30.5.0 → 30.5.1 (patch)
- **jest**: 30.5.0 → 30.5.1 (patch)
- **fast-uri**: 4.1.3 → 4.1.4 (patch)

## [23.0.0] - 2026-09-02

### Breaking
- Renamed the package `ch.admin.bit.jeap.errorhandling.domain.eventHandler` to
  `ch.admin.bit.jeap.errorhandling.domain.eventhandler` to follow the Java package naming convention.
  `ErrorEventHandlerService` is the only public type in that package. Service instances that import it have to
  update the import; no other change is required.

## [22.6.0] - 2026-09-01

### Added
- Handle failed Spring Modulith publications and send retry or discard commands through the transactional outbox.
- Consume failed Modulith publications from a dedicated, configurable Kafka topic.
- Route Modulith retry and discard commands through the Kafka cluster on which the failure event was consumed.
- Show the error origin and Modulith publication details and actions in the UI.
- Retry temporary Modulith publication failures automatically with the resend scheduler, escalating them to a
  permanent error once the resending strategy stops retrying.

### Changed
- Correlate Modulith retry and discard commands with the processing failure event and defer manual-task closure
  until their transactional outbox entry and pending error state have committed.
- Aggregate open-error metrics for Kafka messages and Modulith publications by their effective cluster.

### Dependencies
- **retry-modulith-publication-command**: 1.0.0 -> 1.1.0
- **discard-modulith-publication-command**: 1.0.0 -> 1.1.0

## [22.5.1] - 2026-08-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.0 → 40.5.1 (patch)

## [22.5.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.4.0 → 40.5.0 (minor)

## [22.4.0] - 2026-08-28

### Dependencies
- **jest-environment-jsdom**: 30.4.1 → 30.5.0 (minor)
- **jest**: 30.4.2 → 30.5.0 (minor)

## [22.3.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.2.0 → 40.4.0 (minor)

## [22.2.0] - 2026-08-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.1.0 → 40.2.0 (minor)
- **picomatch**: 4.0.5 → 4.0.7 (patch)
- **node-gyp**: 13.0.1 → 13.0.2 (patch)

## [22.1.0] - 2026-08-24

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.0.0 → 40.1.0 (minor)

## [22.0.1] - 2026-08-23

### Dependencies
- **fast-uri**: 4.1.2 → 4.1.3 (patch)

## [22.0.0] - 2026-08-21

### Changed
- `ErrorEventHandlerServiceTest` installs the Avro class whitelist introduced by jeap-messaging 18.0.0, as the
  `@DataJpaTest` slice does not apply the auto configuration installing it.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.5.0 → 40.0.0 (major)
- **sass**: 1.103.0 → 1.103.1 (patch)

## [21.2.0] - 2026-08-20

### Dependencies
- **sass**: 1.102.0 → 1.103.0 (minor)

## [21.1.0] - 2026-08-19

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 39.0.1 → 39.5.0 (minor)
- **@oblique/oblique**: 15.4.3 → 15.4.4 (patch)
- **@jeap/jeap-frontend-license-checker**: 1.0.1 → 1.0.2 (patch)

## [21.0.2] - 2026-08-18

### Changed
- Replaced the frontend license checker with `@jeap/jeap-frontend-license-checker`. The generated third-party notices now carry the full license texts of the redistributed dependencies, and the license steps run as part of the npm frontend build.

## [21.0.1] - 2026-08-17

### Changed
- The topic configuration is validated at startup: the error handling service refuses to start if
  `jeap.errorhandling.topic` and `jeap.errorhandling.deadLetterTopicName` name the same topic, or if
  `jeap.errorhandling.topic` is missing.

## [21.0.0] - 2026-08-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.6.0 → 39.0.1 (major)

## [20.2.0] - 2026-08-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.2.0 → 38.6.0 (minor)
- **conventional-changelog**: 8.1.1 → 8.1.3 (patch)

## [20.1.0] - 2026-08-10

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.1.0 → 38.2.0 (minor)

## [20.0.1] - 2026-08-09

### Dependencies
- **conventional-changelog**: 8.1.0 → 8.1.1 (patch)

## [20.0.0] - 2026-08-06

### Dependencies
- **com.microsoft.playwright:playwright**: 1.61.0 → 1.62.0 (minor)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 38.0.1 → 38.1.0 (minor)
- **zone.js**: 0.15.1 → 0.16.2 (minor)
- **ts-jest**: 29.1.3 → 29.4.12 (minor)
- **picomatch**: 4.0.4 → 4.0.5 (patch)
- **node-gyp**: 12.4.0 → 13.0.1 (major)
- **jest-preset-angular**: 16.2.0 → 17.0.0 (major)
- **fast-uri**: 3.1.5 → 4.1.2 (major)
- **date-fns**: 3.6.0 → 4.4.0 (major)
- **conventional-changelog**: 6.0.0 → 8.1.0 (major)
- **commander**: 13.1.0 → 15.0.0 (major)
- **angular-oauth2-oidc**: 20.0.3 → 22.0.2 (major)
- **@babel/core**: removed erroneous override (transitive, managed by @angular/build)

## [19.0.1] - 2026-08-04

### Changed

- Update Angular to 21.2.19 and fast-uri to 3.1.5 or higher to fix security vulnerabilities.

## [19.0.0] - 2026-08-02

### Dependencies
- **org.codehaus.mojo:exec-maven-plugin**: 3.0.0 → 3.6.3 (minor)
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 37.2.0 → 38.0.1 (major)

## [18.8.0] - 2026-07-30

### Added
- New property `jeap.errorhandling.frontend.pams-enabled` (default `true`) to deactivate the PAMS/ePortal
  integration. With `pams-enabled: false`, the UI does not contact the ePortal backend, hides the header
  controls served by PAMS and mocks the PAMS session; `pams-environment` is then no longer required.

### Fixed
- Fix intermittent HTTP 500 responses of the prometheus scrape endpoint: the rows of the
  `eh_open_errors_by_cluster` gauge were removed and re-registered on every metrics update, which made a
  concurrent scrape fail with a duplicate labels error. Clusters without open errors are now reported with
  the value 0 instead of being removed from the gauge.

## [18.7.1] - 2026-07-22

### Changed
- Update vulnerable transitive frontend dependencies (@babel/core, fast-uri, immutable).

## [18.7.0] - 2026-07-20

### Changed
- Update to jeap-spring-boot-parent 37.0.0 and use standalone WireMock transitively from the security test starter.

## [18.6.0] - 2026-07-09

### Added

- Add "no Jira ticket" filter to the error list view
- Persist the "no Jira ticket" filter, sort order and page size of the error list view in local storage
- Make the defaults of the "no Jira ticket" filter and the error state filter configurable
  (`jeap.errorhandling.error-list.default-no-ticket-filter` / `default-state-filter`), locally persisted user settings take precedence
- Add Playwright browser end-to-end tests for the main UI use cases
- Add repository documentation under `docs/` (architecture, message flows, configuration, operations, ...)

## [18.5.0] - 2026-07-03

### Added

- Add configurable and locally persisted default ordering for error groups

## [18.4.0] - 2026-06-23

### Changed

- Update parent from 35.6.0 to 35.11.0

## [18.3.1] - 2026-06-16

### Changed

- Update frontend dependencies to fix security vulnerabilities (Angular to 21.2.17, @babel/core to 7.29.6)

## [18.3.0] - 2026-06-12

### Changed

- Update parent from 35.5.0 to 35.6.0

## [18.2.0] - 2026-06-11

### Added

- Add dependency `jeap-spring-boot-web-config-starter`

### Changed

- Update default Content Security Policy (CSP) for the SPA frontend to be compatible with Oblique
- Serve `index.html` at the application root via forward instead of redirect

### Fixed

- Fix frontend unit test execution after the Angular 21 / jest-preset-angular upgrade and run the UI test suite during
  the Maven build before the production build
- Make the error list date-range test timezone-independent so it passes on CI (UTC)
- Clean up frontend test output: remove leftover debug logging, fix component test setups (missing modules / stubbed
  child components / registered SVG icons) and migrate role filters off the deprecated `hasRole` signature

## [18.1.0] - 2026-06-04

### Changed

- Update parent from 35.0.0 to 35.3.0

## [18.0.0] - 2026-05-28

### Changed

- Official release with spring boot 4
- Tracing stack migrated from Brave/Zipkin to OpenTelemetry.
- New column `original_trace_context_sampled boolean` on `error`. Needed so the sampling decision captured from the
  origin trace is preserved across persisted errors and honored when `KafkaFailedEventResender` replays the event.
  Rows written prior to this version carry `NULL` and are treated as sampled on resend (legacy-compatible default).
- Upgrade some frontend dependencies to fix vulnerabilities

## [16.8.0] - 2026-04-29

### Changed

- Update quadrel-enterprise-ui/auth to fix Lodash vulnerability

## [16.7.0] - 2026-04-16

### Changed

- Update parent from 33.2.0 to 33.3.0

## [16.6.1] - 2026-04-14

### Fixed

- use @Async instead of CompletableFuture.runAsync to prevent classloading issues
- flush to ensure all sends have actually reached the broker and then commit sync

## [16.6.0] - 2026-04-13

### Changed

- Update parent from 33.1.1 to 33.2.0

## [16.5.0] - 2026-04-09

### Changed

- Update parent from 33.1.0 to 33.1.1

## [16.4.0] - 2026-04-09

### Changed

- Update parent from 33.0.0 to 33.1.0

## [16.3.0] - 2026-04-02

### Changed

- Update parent from 32.0.0 to 33.0.0

## [16.2.0] - 2026-03-31

### Changed

- Update parent from 31.5.0 to 32.0.0

## [16.1.3] - 2026-03-31

### Changed

- Updated @quadrel-enterprise-ui/auth to version 20.1.2

## [16.1.2] - 2026-03-30

### Fixed

- Fix mass delete of errors by using a single transaction and skipping already deleted errors instead of failing the whole request


## [16.1.1] - 2026-03-27

### Fixed

- Refactor app.module.ts to inject QdConfigService directly and remove deferred injector usage

## [16.1.0] - 2026-03-26

### Changed

- Update parent from 31.4.0 to 31.5.0

## [16.0.0] - 2026-03-24

### Changed

- Updated Angular dependencies to version 21
- Updated Oblique to version 15.1.2
- Replaced `@quadrel-services/qd-auth` with `@quadrel-enterprise-ui/auth`
- Updated Jest to version 30
- Added total item count display to paginator in error list, error group list and error group details list

## [15.21.0] - 2026-03-23

### Changed

- Update parent from 31.0.0 to 31.4.0

## [15.20.0] - 2026-03-12

### Changed

- Update parent from 30.20.0 to 31.0.0

## [15.19.0] - 2026-03-10

### Changed

- Update parent from 30.19.0 to 30.20.0

## [15.18.0] - 2026-03-05

### Changed

- Update parent from 30.18.0 to 30.19.0

## [15.17.0] - 2026-03-02

### Changed

- Update parent from 30.15.0 to 30.18.0

## [15.16.2] - 2026-01-30

### Fixed

- Corrected ErrorStubs to use different publishers for errorEventService and causingEventService. 

## [15.16.1] - 2026-01-29

### Fixed

- Correct resend information header jeap_eh_target_service, take publisher from errorEventMetadata

## [15.16.0] - 2026-01-28

### Changed

- Update parent from 30.14.0 to 30.15.0

## [15.15.0] - 2026-01-27

### Changed

- Update parent from 30.8.0 to 30.14.0
- Adapt ErrorHandlingIT that ErrorHandlingTargetFilter won't filter out

## [15.14.0] - 2026-01-22

### Changed

- Add resend information to headers (jeap_eh_target_service and jeap_eh_error_handling_service) in resend
 
## [15.13.0] - 2026-01-15

### Changed

- Update parent from 30.7.0 to 30.8.0

## [15.12.0] - 2026-01-07

### Changed

- Update parent from 30.6.0 to 30.7.0

## [15.11.0] - 2025-12-23

### Changed

- Update parent from 30.5.0 to 30.6.0

## [15.10.0] - 2025-12-19

### Changed

- Update parent from 30.4.1 to 30.5.0

## [15.9.1] - 2025-12-18

### Changed

- Fixed: When saving reoccurring causing events, save headers and metadata as well
- Update parent from 30.4.0 to 30.4.1

## [15.9.0] - 2025-12-17

### Changed

- Update parent from 30.3.0 to 30.4.0

## [15.8.0] - 2025-12-16

### Changed

- Update parent from 30.2.0 to 30.3.0
- Removed unused KafkaFailedEventResenderMulticlusterIT

## [15.7.1] - 2025-12-12

### Fixed

- update existing CausingEvent anyways to enable migration to a new Kafka cluster

## [15.7.0] - 2025-12-08

### Changed

- Update parent from 30.1.0 to 30.2.0

## [15.6.0] - 2025-12-05

### Changed

- Update parent from 30.0.0 to 30.1.0

## [15.5.0] - 2025-12-03

### Changed

- Update parent from 29.4.0 to 30.0.0

## [15.4.0] - 2025-12-02

### Changed

- Update parent from 29.2.0 to 29.4.0

## [15.3.0] - 2025-11-28

### Changed

- Update parent from 28.3.0 to 29.2.0

## [15.2.0] - 2025-11-18

### Changed

- Refactored dead letter reactivation process to support larger maxRecords (now up to 100.000) and batch processing.

## [15.1.0] - 2025-11-14

### Changed

- Update parent from 27.4.1 to 28.3.0

## [15.0.0] - 2025-11-07

### Changed

-  Breaking Change
    - **Removed** the PostgreSQL `afterMigrate` script (previously required only for Cloud Foundry).
    - **Updated** Flyway migration path to `db/migration`.
    - **Cloud Foundry deployments are no longer supported** starting with this version.

## [14.2.0] - 2025-11-05

### Changed

- Determine target cluster for retries based on the format of the original message
- If the original message is not in a format the cluster where the FailedEvent was consumed supports, a cluster
  with a serialization format that matches the original message format will be chosen

## [14.1.1] - 2025-11-04

### Fixed

- Register locale support for multiple languages


## [14.1.0] - 2025-11-03

### Changed

- Update parent from 27.4.0 to 27.4.1
- Consumer only active on default cluster
- Added new metric eh_errors_by_cluster

## [14.0.0] - 2025-10-30

### Changed

- Updated Angular dependencies to version 20.
- Update Oblique to version 14.0.2


## [13.0.4] - 2025-10-22

### Changed

- `KafkaErrorHandlingConfiguration` now uses `AutoConfiguration` instead of `@Configuration` and `@ComponentScan`, avoiding bean duplication errors during startup.

## [13.0.3] - 2025-10-20

### Changed

- Jira integration no longer sets the reporter field when creating an issue, the field defaults to the user creating the issue.
- Shortening the i18n texts for the "Create Jira Issue" button in the error detail view.

## [13.0.2] - 2025-10-14

### Changed

- Enhance topic configuration startup validation to check multicluster configuration

## [13.0.1] - 2025-10-11

### Changed

- Cleaned up test code

## [13.0.0] - 2025-10-08

### Changed

- Breaking change: The support for the deprecated EvenProcessingFaileEvent has been removed. This will break the
  handling of errors published by microservices which use a jeap-messaging library version before 4.0.0.

## [12.3.0] - 2025-10-07

### Changed

- Added support for token authentication to the Jira integration.

## [12.2.0] - 2025-10-07

### Changed

- The error handling service will now retry the processing of failed messages when temporary problems occur
  (e.g., database connection issues) and will no longer send the messages to the dead letter topic in this case.


## [12.1.3] - 2025-10-07

### Changed

- Fixed server-side pagination/sorting in the error list.

## [12.1.2] - 2025-10-07

### Changed

- Fixed the sort order problem in the error list.

## [12.1.1] - 2025-10-07

- Fixed the error status drop-down of the error search view from automatically reverting to PERMANENT.

### Changed

## [12.1.0] - 2025-10-03

### Changed

- Update parent from 27.3.0 to 27.4.0

## [12.0.0] - 2025-10-01

### Changed

- Redesign Error Group Search
- Added Error Group Detail View
- Added Jira Integration
- Updated parent from 27.2.0 to 27.3.0

## [11.16.0] - 2025-09-29

### Changed

- Update parent from 27.2.0 to 27.3.0

## [11.15.0] - 2025-09-22

### Changed

- Added metric eh_error_groups_with_open_errors and a new test class for the metrics service.

## [11.14.0] - 2025-09-19

### Changed
- Update parent from 27.1.1 to 27.2.0

## [11.13.0] - 2025-09-11

### Changed

- Update parent from 26.76.0 to 27.1.1

## [11.12.1] - 2025-09-04

### Bugfix

- RetryEvent is no longer possible when the state is 'deleted'.

## [11.12.0] - 2025-09-02

### Changed

- Update parent from 26.75.1 to 26.76.0

## [11.11.0] - 2025-08-29

### Changed

- Update parent from 26.74.0 to 26.74.1

### Fixed

- Fix error payload deserialization.

## [11.10.0] - 2025-08-26

### Changed

- Update parent from 26.72.0 to 26.74.0

## [11.9.0] - 2025-08-05

### Changed

- Update parent from 26.71.0 to 26.72.0

## [11.8.2] - 2025-08-04

### Bugfix

- Error is no longer deleted when cancelling or closing the "Ignore Error" modal.

## [11.8.1] - 2025-07-31

### Changed

- The sort for the error list view, is kept after filtering, reloading or by a resend.

## [11.8.0] - 2025-07-25

### Changed

- Update parent from 26.68.0 to 26.71.0

## [11.7.1] - 2025-07-10

### Changed

- The resend functionality from the dead letter topic can now handle headers, which is needed for keeping the signatures.

## [11.7.0] - 2025-07-08

### Changed

- Update parent from 26.67.0 to 26.68.0

## [11.6.0] - 2025-07-04

### Changed

- Update parent from 26.65.0 to 26.67.0

## [11.5.0] - 2025-06-26

### Changed

- Send only a list of IDs for mass mutation requests to minimize request size
- Update parent from 26.61.0 to 26.65.0

## [11.4.0] - 2025-06-17

### Changed

- Update parent from 26.57.0 to 26.61.0

## [11.3.0] - 2025-06-13

### Changed

- Update parent from 26.55.0 to 26.57.0

## [11.2.1] - 2025-06-11

### Changed

- Add public modifier for TaskDetailDto

## [11.2.0] - 2025-06-06

### Changed

- Update parent from 26.43.2 to 26.55.0

## [11.1.0] - 2025-04-15

### Changed

- Update parent from 26.43.1 to 26.43.2

## [11.0.0] - 2025-04-09

### Changed

- Breaking change: Validate frontend properties, they have to be set now
- Update parent from 26.42.0 to 26.43.1

## [10.3.0] - 2025-04-01

### Changed

- Update parent from 26.33.0 to 26.42.0

## [10.2.0] - 2025-03-06

### Changed

- Update parent from 26.31.0 to 26.33.0

## [10.1.0] - 2025-03-05

### Changed
- Update parent to 26.31.0 

## [10.0.1] - 2025-02-26

### Bugfix
- UI: Suppresses the useless and misleading error message from ServiceNavigation


## [10.0.0] - 2025-02-26

### Changed
- **BREAKING** - Removed default values for the following Spring properties:
  - `jeap.errorhandling.frontend.ticketingSystemUrl`
  - `log.deep-link.base-url`

## [9.10.0] - 2025-02-25

### Added

- Added @bbc/apache2-license-checker for automated license checking at build time.
- Use @license-checker instead of @generate-license-file as license file generator package.

## [9.9.0] - 2025-02-19

### Changed

- Update parent from 26.24.2 to 26.26.0
- Show whether a message/event has been signed or not in the ui

## [9.8.1] - 2025-02-18

### Changed

- DLT reactivation consumes messages until the desired number of records is reached

## [9.8.0] - 2025-02-13

### Changed

- Update parent from 26.23.0 to 26.24.2
- Disable license plugins for service instances

## [9.7.0] - 2025-02-10

### Changed

- Update parent from 26.22.3 to 26.23.0
- Publish to maven central

## [9.6.0] - 2025-02-07

### Added

- Added endpoint to reactivate messages from the dead letter topic to the error handling service. 

## [9.5.0] - 2025-01-27

### Changed

- Prepare repository for Open Source distribution

## [9.4.2] - 2025-01-23

### Bugfix

- Error Group List UI: Role #view and #edit have now an effect on the UI

## [9.4.1] - 2025-01-20

### Changed

- Error Group List UI: Truncate long error messages; Min. with for columns

## [9.4.0] - 2025-01-14

### Changed

- Added the module jeap-error-handling-service-instance which will instantiate a jeap error handling service instance when used as parent project.
- Update parent from 26.21.1 to 26.22.3

## [9.3.0] - 2024-12-19

### Changed

- Update parent from 26.15.0 to 26.21.1

## [9.2.0] - 2024-11-22

### Changed

- Update to @angular/core@18 @angular/cli@18
- Update @oblique/oblique to v12.0.1

## [9.1.0] - 2024-11-19

### Changed

- Replaced HeaderWidget.js with ServiceNavigation

- Improved several features in UI such as:
    - Setting 'PERMANENT' as default in search
    - Search for closing reason now works as a substring search
    - Stacktrace in detail view is now wrapped
    - Error message in detail view is not truncated anymore
    - Logs in detail view are now opened in a new tab

## [9.0.0] - 2024-11-12

### Changed

- Breaking change: the 'errorhandling' resource has been renamed to 'error' which means role names need to be updated.
  - errorhandling_#view -> error_#view
  - errorhandling_#retry -> error_#retry
  - errorhandling_#delete -> error_#delete
- Added a new view that collects similar permanent errors into groups. To access and/or modify groups the 'view' and/or 
  'edit' operations are needed on the 'errorgroup' resource:
  - errorgroup_#view
  - errorgroup_#edit

## [8.22.1] - 2024-10-29

### Changed

- Resending events from an unknown cluster automatically to the default cluster respecting a producer cluster override if configured.

## [8.22.0] - 2024-10-17

### Changed

- Update parent from 26.3.0 to 26.4.0

## [8.21.0] - 2024-09-25

### Changed

- Use URI variable in TaskManagementClient instead String concatenation

## [8.20.0] - 2024-09-20

### Changed

- Update parent from 26.2.2 to 26.3.0

## [8.19.1] - 2024-09-17

### Changed

- Add new error page in case of forbidden access
- Update jeap-spring-boot-parent from 26.0.0 to 26.2.2

## [8.19.0] - 2024-09-06

### Changed

- Update parent from 25.6.0 to 26.0.0

## [8.18.0] - 2024-09-05

### Changed

- Override with higher priority the value of the default property `jeap.messaging.kafka.errorTopicName` with
  `jeap.errorhandling.deadLetterTopicName` to avoid importing values of common configurations

## [8.17.0] - 2024-09-02

### Changed

- Update parent from 25.4.0 to 25.6.0
- Add a startup check to avoid a misconfigured dead letter topic from the default error topic

## [8.16.0] - 2024-08-22

### Changed

- Update parent from 25.3.1 to 25.4.0

## [8.15.2] - 2024-08-14

### Changed

- Update parent from 24.5.0 to 25.3.1
- Removed jeap-spring-boot-db-migration-starter dependency.

## [8.15.1] - 2024-07-18

### Changed

- Add flyway-database-postgresql dependency

## [8.14.0] - 2024-07-16

### Changed

- Update parent from 24.4.0 to 24.5.0, including the upgrade to Spring Boot 3.3.1

## [8.13.0] - 2024-07-10

### Changed

- add jeap-spring-boot-db-migration-starter dependency for rhos

## [8.12.0] - 2024-05-22

### Changed

- Upgrade to Angular version 17.3.9 and Oblique version 11.1.2
- Upgrade to typescript 5

## [8.11.0] - 2024-04-30

### Changed

- Added user interaction log on error details view.

## [8.10.0] - 2024-03-28

### Changed

- Update parent from 23.10.4 to 23.12.0

## [8.9.1] - 2024-03-12

### Changed

- Improve transaction handling in housekeeping service

## [8.9.0] - 2024-03-05

### Changed

- Upgraded to jeap parent 23.10.0
- Replaced WebClient with RestClient and removed reactive dependencies (webflux, ractor)

## [8.8.1] - 2024-02-05

### Changed

- Improve direct frontend route navigation redirection

## [8.8.0] - 2024-02-05

### Changed

- Update parent from 22.5.0 to 23.0.0

## [8.7.0] - 2024-01-25

### Changed

- Update parent from 22.2.3 to 22.5.0

## [8.6.0] - 2024-01-23

### Changed

- Update parent from 22.1.0 to 22.2.3

## [8.5.0] - 2024-01-16

### Changed

- Update parent from 22.0.0 to 22.1.0

## [8.4.1] - 2024-01-16

### Fixed

- Correctly deserialize event payloads from older versions without cluster name

## [8.4.0] - 2024-01-09

### Changed

- Update parent from 21.2.0 to 22.0.0

## [8.3.0] - 2023-12-19

### Changed

Log Deep Link simplified: the splunk specific configuration replaced with a generic configuration

- all splunk.* configurations are removed
- the new configuration log.deep-link.base-url can be used to configure the url of the logs

## [8.2.0] - 2023-12-14

### Changed

Upgrade jeap-parent from 21.0.2 to 21.2.0 (spring boot 3.2)

## [8.1.3] - 2023-12-07

### Fixed

Set correct frontend origin based on application URL configuration

## [8.1.2] - 2023-12-06

### Fixed

Set correct readOnly=true value to several methods executing only read operations

## [8.1.1] - 2023-11-30

### Changed

Retrieve generic data record deserializer for kafka cluster from jeap-messaging (adds AWS Glue Schema Registry support)

## [8.1.0] - 2023-11-24

### Changed

Add multi-kafka-cluster support for the error handling service

## [8.0.1] - 2023-11-29

### Fixed

Fix silent renew by providing correct redirect uri to OAuth

## [8.0.0] - 2023-11-21

### Changed

Upgrade to jeap-parent 21.0.0 with multi-cluster support in jeap-messaging

## [7.0.2] - 2023-10-27

### Fixed

Fix in DeleteDialog: Cancel not possible when deleting

## [7.0.1] - 2023-08-23

### Fixed

Fix date selection being reset in UI after search with DE / CH browser locales

## [7.0.0] - 2023-08-16

### Changed

Upgraded to Spring Boot 3.1.

## [6.22.0] - 2023-08-09

### Changed

- Update parent from 19.16.1 to 19.17.0

## [6.21.0] - 2023-08-08

### Changed

- Update parent from 19.14.0 to 19.16.1

## [6.20.0] - 28.06.2023

- retrieve and store traceIdHigh from traceContext to support traceId128

## [6.19.0] - 2023-06-22

### Changed

- updated to jeap-spring-boot-parent 19.13.0 (refactoring of avro serialization and deserialization in jeap-messaging)

## [6.18.0] - 2023-06-21

### Changed

- use query params to store the filter values of the search error-list

## [6.17.0] - 2023-06-20

### Changed

- remove temporary-error-list-page
- refactor state filter
- fix traceId and eventId search
- add tooltip for reload and delete buttons
- open splunk link in new window

## [6.16.0] - 2023-06-13

### Changed

- Updated jeap-spring-boot-parent from 19.12.1 to 19.12.2

## [6.15.2] - 2023-06-07

### Changed

- Upgraded shedlock libraries from 4.4.0 to 5.4.0 to improve exception handling during maintenance upgrades (JEAP-3580
  and DAZITTPE-9704)

## [6.15.1] - 2023-06-02

### Changed

- Show default error-state in dropdown

## [6.15.0] - 2023-05-30

### Changed

- Update parent from 19.12.0 to 19.12.1

## [6.14.0] - 2023-05-30

### Changed

- Support reading message metadata from failed event if available to avoid deserializing the original event

## [6.13.1] - 2023-05-16

### Fixed

- Avoid displaying retried temporary errors by default

## [6.13.0] - 2023-05-02

### Added

- Enhance UI to encompass simultaneous deleting and resending of multiple events
- Show dialog when manually closing event for entering an optional reason
- Allowed previously closed errors to be manually resent
- Add field to search for stacktrace using regex
- Add field to search closed error given the closing reason
- Implement caching strategy for eventSources, errorCodes and eventNames

### Changed

- Updated qd-auth from 1.0.19 to 13.3.0

## [6.12.0] - 2023-04-21

### Changed

- Update parent from 19.2.0 to 19.10.1

## [6.11.0] - 2023-02-23

### Changed

- Removed search page component and integrated it into the error-list
- Update Angular from 10.2.4 to 13.3.12
- Update Oblique from 5 to 8
-

### Added

- Autocomplete dropdown when searching for event names
- Clear button for each form field
- Endpoint for retrieving configured splunk query template
- Tests for template configuration
- Deeplink to Splunk for each event in error-list and -detail
- Internationalisation keys for all languages

## [6.10.0] - 2023-02-21

### Changed

- Update parent from 19.0.1 to 19.2.0

## [6.9.0] - 2023-02-09

### Changed

- Updated parent from 18.4.0 to 19.0.1
- For performance reasons, remove Spring Data queries in favor of native queries for batch message deletion

## [6.8.0] - 2022-11-17

### Changed

- Updated parent from 18.2.0 to 18.4.0
- Fixed error-handling-service consumer contract validation

## [6.7.0] - 2022-10-31

### Changed

- Update parent from 18.0.0 to 18.2.0

## [6.6.1] - 2022-10-13

### Fixed

- Fixed java flyway migration: String type for UUID columns was not compatible with some postgresql versions

## [6.6.0] - 2022-10-06

### Changed

- Update parent from 17.3.0 to 18.0.0

## [6.5.1] - 2022-10-04

### Fixed

- Replace null chars from the stacktrace of the original error with blank to avoid errors when saving the original error
  to the database

## [6.5.0] - 2022-09-21

### Changed

- Update parent from 17.2.2 to 17.3.0

## [6.4.0] - 2022-09-13

### Changed

- Update parent from 17.1.0 to 17.2.2
- Remove component scan of jeap messaging and import kafka configurations separately in integration tests

## [6.3.0] - 08.08.2022

### Changed

- Update to jEAP spring boot parent 17.1.0

## [6.2.1] - 11.05.2022

### Fixed

- Extracting metadata from the causing event now also works for avro schemas that don't contain the java type hint
  "avro.java.string":"String", i.e. metadata extraction should now also work for schemas that have been registered by  
  non-java microservices.

## [6.2.0] - 02.05.2022

### Added

- add metric tag 'causing_service' to existing metric 'eh_created_permanent_errors'

## [6.1.0] - 05.04.2022

### Added

- New Search Service to search errors with criteria
- New UI-Page to search errors with filter

## [6.0.1] - 21.03.2022

### Changed

- The housekeeping scheduler additionally deletes old causing events and scheduled resends

## [6.0.0] - 03.03.2022

### Changed

- The error handling service no longer sets the 'javax.net.ssl.trustStore' property to the 'truststore.jks' resource on
  start-up.
  Therefore you now will have to define the truststore for SSL connections yourself in your error handling service
  instance. For
  microservices in Cloudfoundry you can do this e.g. in the Cloudfoundry manifest file.

## [5.7.1] - 17.01.2022

### Changed

- Fixed the javadoc generation

## [5.7.0] - 07.01.2022

### Changed

- Use the new TracingKafkaProducerFactory to create wrapped producer with kafka tracing
- update to jeap-spring-boot-parent 15.3.0

## [5.6.0] - 28.12.2021

### Added

- New Scheduler which deletes old Errors (in State 'TEMPORARY_RETRIED' or 'PERMANENT_RETRIED').
  How old they have to be, can be configured (Default is 12 Months).

## [5.5.3] - 27.12.2021

### Fixed

- UI: Fix Pagination
- UI: Fix Silent Refresh
- UI: Display Version Number form POM

## [5.5.2] - 23.12.2021

### Change

- update to jeap-spring-boot-parent 15.2.0 (spring boot 2.6.2)

## [5.5.1] - 22.12.2021

### Fixed

- avoid endless task management calls when attempting to close a deleted task

## [5.5.0] - 15.12.2021

### Added

- the trace context from the original error message is stored in the database and re-injected when resending the message

### Changed

- Upgraded to jeap-spring-boot-parent 15.1.3

## [5.4.2] - 21.09.2021

### Changed

- Improved error message when handling non-avro message payloads

## [5.4.1] - 24.08.2021

### Changed

- Reverted integration tests back to H2 (removed testcontainers)

## [5.4.0] - 23.08.2021

### Changed

- Using native UUID type for persisted UUIDs

## [5.3.0] - 17.08.2021

### Added

- Prometheus metrics for error rates and counts

## [5.2.0] - 09.07.2021

### Changed

- Upgraded to jeap-spring-boot-parent 14.2.0 (optimized kafka default configuration)

## [5.1.1] - 23.06.2021

### Changed

- Upgraded to jeap-spring-boot-parent 14.0.4 (spring boot 2.5.1)

## [5.1.0] - 10.06.2021

### Added

- Added configuration properties for Task Types

## [5.0.2] - 04.06.2021

### Changed

- Update jEAP Parent to 14.0.3 (fixes issue with keycloak token parsing)

## [5.0.1] - 03.06.2021

### Changed

- Update jEAP Parent to 14.0.1

## [5.0.0] - 01.06.2021

### Changed

- Update jEAP Parent to 14.0.0 (Spring Boot 2.5.0)

## [4.3.3] - 06.05.2021

### Changed

- Use @EmbeddedKafka from spring for tests

## [4.3.2] - 06.05.2021

### Changed

- Update jeap parent to 13.7.1 (exposees readiness actuator endpoint)

## [4.3.1] - 19.04.2021

### Fixed

- Schedule retry or mark error as permanent if a technical error occurs during a retry, avoids blocking all other
  retries

## [4.3.0] - 08.04.2021

### Changed

- Changed task type name used to report permanent failures to Agir from 'EventProcessingFailedTaskType' to '
  errorhandling' as requested by Agir.
- Adapted the pact with Agir to the new fine-grained semantic application role support by Agir.

## [4.2.1] - 08.03.2021

### Changed

- Updated QDAuth-Service to v1.0.19

## [4.2.0] - 01.03.2021

### Changed

- Use error-handling to publish error events in a dead-letter-topic configured with
  `jeap.errorhandling.deadLetterTopicName`. This dead-letter-topic must be different from the topic configured with
  `jeap.errorhandling.topic`.
- Updated jeap-spring-boot-parent to 13.6.7

## [4.1.1] - 23.02.2021

### Changed

- Updated jeap-spring-boot-parent to 13.6.3

## [4.1.0] - 22.02.2021

### Changed

- Updated jeap-spring-boot-parent to 13.6.2 (REST tracing improvements, jeap-messaging contract logging improvements)

## [4.0.3] - 11.02.2021

### Bugfix

- Fix message ID for command retrieved from identity.eventId instead of identity.id

## [4.0.2] - 04.02.2021

### Bugfix

- Fix URL to /api/error

## [4.0.1] - 29.01.2021

### Changed

- Use QDAuth-Service v1.0.12 for jeap-errorhandling-ui

## [4.0.0] - 26.01.2021

### Changed

- Switched to jeap-messaging (via new jeap-spring-boot-parent)
- Added support for the 'old' EventProcessingFailedEvents

## [3.0.0] - 08.01.2021

### Changed

- Switched to semantic roles
- Upgraded UI to Angular 10 and Oblique 5

## [2.0.1] - 2020-11-25

### Changed

- Updated to latest parent, including Javadoc

## [2.0.0] - 2020-11-16

### Changed

- Switched to agir_#update role instead of agir_write role in Pact specification.

## [1.8.2] - 2020-11-13

### Changed

- Updated jeap parent to 10.1.0 which contains a fix to no longer request unnecessary offline tokens from Keycloak.

## [1.8.1] - 2020-09-03

### Changed

- Updated jeap parent to 9.0.0-76
- Updated to jeap-spring-boot-parent version 8.0.0 and adapted Pact tests to reflect the Pact related changes made in
  the new jeap parent version.

### Fixed

- AvroDeserializer instances now get closed, improved synchronization on lazy initialization of task types.

## [1.8.0] - 2020-08-06

### Changed

- Updated dependencies and Spring Boot 2.3

### Fixed

- Fixed a bug in configuring the mobile PAMS header widget that caused the PAMS header widget to always fetch its login
  state
  from the REF PAMS environment ignoring the pamsEnvironment configuration property which would lead to an immediate
  logout of the
  user if the user would not happen to be logged-in on REF already at the same time.

## [1.7.1] - 2020-07-01

### Changed

- Make sure system in task submitted to agir matches task type configuration

## [1.7.0] - 2020-06-25

### Changed

- Updated to domain event version 5.1.0 with processId

## [1.6.6] - 2020-06-22

### Changed

- Fixed wrong folder name for postgresql after migrate scipts

## [1.6.5] - 2020-06-22

### Changed

- Update to latest jeap parent 6.0.2 incl, fix for startup bug

## [1.6.4] - 2020-06-16

### Changed

- Update to latest jeap parent 6.0.1

## [1.6.3] - 2020-06-15

### Changed

- Removed logging of HTTP headers on requests to task management

## [1.6.2] - 2020-06-12

### Fixed

- Fix error states not updated after task management synchronisation
- Upgraded to jeap-spring-boot-parent version 5.3.2-50

## [1.6.1] - 2020-06-05

### Changed

- Removed unused config property 'role' on DefaultTaskFactoryProperties
- Upgraded to jeap-spring-boot-parent version 5.3.1-48

## [1.6.0] - 2020-05-29

### Changed

- Adapted to the changed authentication method expectations of the Agir task management service, i.e. switched from
  basic auth to OAuth2.
- Upgraded to jeap-spring-boot-parent version 5.0.1-42
- Switched to jeap-spring-boot-swagger-starter for OpenAPI/Swagger integration.

## [1.5.0] - 2020-04-28

### Changed

- Adapted the manual task service integration to the current Agir manual task service API.
- Added consumer driven contract testing with Pact for the Agir manual task service.

## [1.4.0] - 2020-04-15

### Changed

* Use new EventProcessingFailedEvent instead of errorevent
* Update to domainevent library 4.6.0

## [1.4.0] - 2020-04-15

### Changed

- Upgraded to jeap-spring-boot-parent version 4.7.0-28 to add support for accessing basic auth protected Kafka schema
  registries.

## [1.3.1] - 2020-03-23

### Fixed

- Application was packaged as Fat-Jar preventing it from use as dependency

## [1.3.0] - 2020-03-23

### Added

- Connection to manual task service

#

## [1.2.1] - 2020-03-12

### Fixed

- Fixed 'Resending messages fails on a Kafka cluster that requires authentication'.

## [1.2.0] - 2020-03-06

### Added

- Add frontend
- Various configuration options

### Changed

- Data model: 1 Event -> n Errors, one for each retry

### Fixed

- Rescheduling timing

## [1.1.0] - 2020-02-27

### Added

- Added persistence for the failed events received
- Added automatic resending of events that failed with a temporary error

## [1.0.0] - 2020-02-05

### Added

- Basic error handling skeleton including a queue listener, monitoring/loggin/auth integration,
  Flyway / JPA using PostgreSQL, local development setup

### Changed

Nothing

### Removed

Nothing
