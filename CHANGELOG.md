# Changelog

All notable changes to this project will be documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.0.0/), and this project adheres
to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [17.3.1] - 2027-01-02

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.7.0 → 12.7.1 (patch)

## [17.3.0] - 2027-01-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.6.1 → 44.7.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 8.7.1 → 8.8.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 8.7.1 → 8.8.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 14.3.1 → 14.4.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.6.0 → 12.7.0 (minor)

## [17.2.0] - 2026-12-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.5.0 → 44.6.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 8.4.0 → 8.7.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 8.4.0 → 8.7.1 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 14.2.0 → 14.3.1 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.5.0 → 12.6.0 (minor)

## [17.1.0] - 2026-12-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.2.0 → 44.5.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 14.1.0 → 14.2.0 (minor)

## [17.0.0] - 2026-12-24

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 44.1.0 → 44.2.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 8.3.0 → 8.4.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 8.3.0 → 8.4.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 13.4.0 → 14.1.0 (major)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.3.0 → 12.5.0 (minor)

## [16.1.0] - 2026-12-23

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 7.6.1 → 8.3.0 (minor): a release regenerates only the parts
  whose content or site template changed, the footer reads the running version live, wide tables scroll in their
  own box, and the contents of a page slide in from the right.
- **ch.admin.bit.jeap:jeap-doc-site**: 7.6.1 → 8.3.0 (minor)

## [16.0.0] - 2026-12-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.4.0 → 44.1.0 (major)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 7.6.0 → 7.6.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 7.6.0 → 7.6.1 (patch)
- **com.microsoft.playwright:playwright**: 1.66.0 → 1.66.1 (patch)

## [15.4.0] - 2026-12-21

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 7.5.1 → 7.6.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 7.5.1 → 7.6.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 13.3.0 → 13.4.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.2.0 → 12.3.0 (minor)

## [15.3.0] - 2026-12-20

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.1.1 → 12.2.0 (minor)

## [15.2.0] - 2026-12-19

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.3.0 → 43.4.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 7.2.0 → 7.5.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 7.2.0 → 7.5.1 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 13.1.0 → 13.3.0 (minor)
- **com.microsoft.playwright:playwright**: 1.65.2 → 1.66.0 (minor)

## [15.1.0] - 2026-12-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 43.1.0 → 43.3.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 7.1.0 → 7.2.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 7.1.0 → 7.2.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.1.0 → 12.1.1 (patch)

## [15.0.0] - 2026-12-17

### Changed
- The doc service 7 builds the deployments site in parts: a shell, a part per system and a part per Jira project.
  A webhook call rebuilds only the shell and the parts it names. `DocSiteExampleIT` expects these parts.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.9.1 → 7.1.0 (major)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.9.1 → 7.1.0 (major)

## [14.0.0] - 2026-12-17

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.8.1 → 43.1.0 (major)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 12.4.0 → 13.1.0 (major)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 12.0.0 → 12.1.0 (minor)

## [13.1.1] - 2026-12-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.8.0 → 42.8.1 (patch)

## [13.1.0] - 2026-12-15

### Added
- A fourth site, **deployments**, generated from a Deployment Log Service. The upstream stub serves its
  `/docs-api` below `/deploymentlog`, computed from `deployment-log.yml` over the stubbed landscape. The OAuth
  mock issues the reader and the webhook notifier clients.
- `DocSiteExampleIT` asks for a full deployment-log import and checks the deployment site: its pages, the colors
  of the current state, the version diagram and the details page in the browser, the excerpt on the architecture
  pages, and the webhook.
- `start.sh` asks for a full deployment-log import and waits until the deployment site is published.

## [13.0.0] - 2026-12-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.6.1 → 42.8.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.5.0 → 6.9.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.5.0 → 6.9.1 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 12.3.0 → 12.4.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 10.5.0 → 12.0.0 (major)

## [12.7.1] - 2026-12-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.6.0 → 42.6.1 (patch)

## [12.7.0] - 2026-12-10

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.5.0 → 42.6.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.3.0 → 6.5.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.3.0 → 6.5.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 12.2.0 → 12.3.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 10.4.0 → 10.5.0 (minor)

## [12.6.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.3.1 → 42.5.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.2.0 → 6.3.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.2.0 → 6.3.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 12.1.0 → 12.2.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 10.3.0 → 10.4.0 (minor)

## [12.5.0] - 2026-12-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.3.0 → 42.3.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.1.1 → 6.2.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.1.1 → 6.2.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 10.1.0 → 10.3.0 (minor)

## [12.4.0] - 2026-12-08

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.2.0 → 42.3.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.1.0 → 6.1.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.1.0 → 6.1.1 (patch)

## [12.3.0] - 2026-12-07

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.0.1 → 6.1.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.0.1 → 6.1.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 12.0.0 → 12.1.0 (minor)

## [12.2.0] - 2026-12-06

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 10.0.0 → 10.1.0 (minor)

## [12.1.0] - 2026-12-05

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 42.0.0 → 42.2.0 (minor)

## [12.0.0] - 2026-12-04

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 6.0.0 → 6.0.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 6.0.0 → 6.0.1 (patch)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 9.0.1 → 10.0.0 (major)

## [11.0.0] - 2026-12-04

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.46.0 → 42.0.0 (major)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 5.1.1 → 6.0.0 (major)
- **ch.admin.bit.jeap:jeap-doc-site**: 5.1.1 → 6.0.0 (major)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.24.0 → 12.0.0 (major)
- **io.rest-assured:json-path-gpath**: added as test dependency, REST Assured 7 no longer brings a JSON path engine with `rest-assured`

## [10.0.0] - 2026-12-03

### Changed
- The stubbed reaction observer serves its graph in the V2 format at `/api/v2/graphs`, which is what the doc
  service imports since 4.21.0.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.45.0 → 41.46.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.20.0 → 5.1.1 (major)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.20.0 → 5.1.1 (major)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.22.0 → 11.24.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.14.0 → 9.0.1 (major)
- **com.microsoft.playwright:playwright**: 1.65.1 → 1.65.2 (patch)

## [9.28.0] - 2026-12-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.44.0 → 41.45.0 (minor)

## [9.27.0] - 2026-11-27

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.19.0 → 4.20.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.19.0 → 4.20.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.21.0 → 11.22.0 (minor)

## [9.26.0] - 2026-11-26

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.42.0 → 41.44.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.18.1 → 4.19.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.18.1 → 4.19.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.20.0 → 11.21.0 (minor)

## [9.25.0] - 2026-11-26

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.13.0 → 8.14.0 (minor)

## [9.24.0] - 2026-11-25

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.41.0 → 41.42.0 (minor)

## [9.23.0] - 2026-11-24

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.17.0 → 4.18.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.17.0 → 4.18.1 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.19.0 → 11.20.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.12.0 → 8.13.0 (minor)

## [9.22.0] - 2026-11-23

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.11.0 → 8.12.0 (minor)
- **com.microsoft.playwright:playwright**: 1.65.0 → 1.65.1 (patch)

## [9.21.0] - 2026-11-20

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.39.0 → 41.41.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.16.0 → 4.17.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.16.0 → 4.17.0 (minor)

### Added
- `sidebar_position`, `sidebar_after` and `sidebar_before` order the pages, groups and microsites of an uploaded chapter: chapter 1 of `jme-doc-service` places "Team and contact" after "Why we built this" and groups its FAQ beside them, and the "Configuration Reference" microsite of chapter 8 places itself right before the uploaded "Configuration overview" page.
- One level of groups inside an uploaded chapter: a folder holding at least one page, labelled and placed among the chapter's other items by its own landing page's front matter - the FAQ group above is one.
- The handbook's "Code Review" page keeps its place with an explicit `sidebar_position: 2` instead of a number prefix on its file name, which `example-docs/handbook/` now shows working for a static site too.
- Every chapter's generated landing page lists its contents in that same order.

## [9.20.0] - 2026-11-19

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.38.0 → 41.39.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.15.0 → 4.16.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.15.0 → 4.16.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.18.0 → 11.19.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.10.0 → 8.11.0 (minor)

## [9.19.0] - 2026-11-18

### Added
- The architecture pages of a scored system and of its components show the live governance excerpt, read from the
  doc service's `/ui-api` and linking into the governance site; `DocSiteExampleIT` drives it in the browser.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.14.0 → 4.15.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.14.0 → 4.15.0 (minor)

## [9.18.0] - 2026-11-18

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.37.0 → 41.38.0 (minor)

## [9.17.0] - 2026-11-16

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.13.0 → 4.14.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.13.0 → 4.14.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.17.0 → 11.18.0 (minor)
- **com.microsoft.playwright:playwright**: 1.64.0 → 1.65.0 (minor)

## [9.16.0] - 2026-11-15

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.9.0 → 8.10.0 (minor)

## [9.15.0] - 2026-11-14

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.11.0 → 4.13.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.11.0 → 4.13.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.8.0 → 8.9.0 (minor)

## [9.14.0] - 2026-11-13

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.36.0 → 41.37.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.9.0 → 4.11.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.9.0 → 4.11.0 (minor)

## [9.13.0] - 2026-11-12

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.35.0 → 41.36.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.8.1 → 4.9.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.8.1 → 4.9.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.16.0 → 11.17.0 (minor)

## [9.12.1] - 2026-11-11

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.8.0 → 4.8.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.8.0 → 4.8.1 (patch)

## [9.12.0] - 2026-11-10

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.34.0 → 41.35.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.7.0 → 4.8.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.7.0 → 4.8.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.15.2 → 11.16.0 (minor)

## [9.11.0] - 2026-11-09

### Added
- A third site, `governance`, at `/site/governance/`: the scores and rule conformance of the Governance Service, published by the governance import.
- The upstream stub serves the Governance Service's `/docs-api` below `/governance`, computed from the fixture `governance.yml`.
- The clients `jme-doc-governance-reader`, which reads the reports, and `jme-governance-notifier`, which calls the governance webhook.
- `start.sh` reports a completed scoring run to the webhook and waits until the governance site is published.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service**: 4.5.0 → 4.7.0

## [9.10.0] - 2026-11-08

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.7.2 → 8.8.0 (minor)

## [9.9.0] - 2026-11-07

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.4.0 → 4.5.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.4.0 → 4.5.0 (minor)

## [9.8.0] - 2026-11-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.33.0 → 41.34.0 (minor)

## [9.7.0] - 2026-11-05

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.31.0 → 41.33.0 (minor)

## [9.6.0] - 2026-11-04

### Changed

- Enable strict audience validation (`strict-audience-validation: "on"`) with explicit resource IDs `https://resources.jme.admin.ch/jme/<name>` for `jme-doc-service`, `jme-doc-upstream-stub`.
- The OAuth mock server issues the matching token audiences and checks the audience on token introspection.

## [9.5.0] - 2026-11-04

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.30.0 → 41.31.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.15.1 → 11.15.2 (patch)

## [9.4.0] - 2026-11-03

### Changed
- The handbook is a static site: one tree at `/site/handbook/` without environments, uploaded by its own pipeline client `jme-handbook-pipeline` with the site-level role, and linked as a tab in the header bar.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.3.0 → 4.4.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.3.0 → 4.4.0 (minor)

## [9.3.0] - 2026-11-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.1 → 41.30.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.2.1 → 4.3.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.2.1 → 4.3.0 (minor)

## [9.2.1] - 2026-11-02

### Dependencies
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.15.0 → 11.15.1 (patch)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.7.1 → 8.7.2 (patch)

## [9.2.0] - 2026-10-30

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.29.0 → 41.29.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 4.1.0 → 4.2.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 4.1.0 → 4.2.1 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.7.0 → 8.7.1 (patch)

## [9.1.0] - 2026-10-29

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.27.0 → 41.29.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.14.0 → 11.15.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.6.0 → 8.7.0 (minor)

## [9.0.0] - 2026-10-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.24.0 → 41.27.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.17.1 → 4.1.0 (major)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.17.1 → 4.1.0 (major)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.12.0 → 11.14.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.5.0 → 8.6.0 (minor)

## [8.16.0] - 2026-10-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.23.0 → 41.24.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.17.0 → 3.17.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.17.0 → 3.17.1 (patch)

## [8.15.0] - 2026-10-23

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.16.1 → 3.17.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.16.1 → 3.17.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.11.0 → 11.12.0 (minor)

## [8.14.0] - 2026-10-21

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.22.0 → 41.23.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.16.0 → 3.16.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.16.0 → 3.16.1 (patch)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.4.0 → 8.5.0 (minor)
- **com.microsoft.playwright:playwright**: 1.63.0 → 1.64.0 (minor)

## [8.13.0] - 2026-10-19

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.21.0 → 41.22.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.15.0 → 3.16.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.15.0 → 3.16.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.3.1 → 8.4.0 (minor)

## [8.12.0] - 2026-10-18

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.14.0 → 3.15.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.14.0 → 3.15.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.10.0 → 11.11.0 (minor)

## [8.11.0] - 2026-10-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.20.0 → 41.21.0 (minor)

## [8.10.0] - 2026-10-14

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.19.0 → 41.20.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.13.0 → 3.14.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.13.0 → 3.14.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.9.0 → 11.10.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.3.0 → 8.3.1 (patch)

## [8.9.0] - 2026-10-12

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.18.1 → 41.19.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.12.1 → 3.13.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.12.1 → 3.13.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.7.0 → 11.9.0 (minor)

## [8.8.0] - 2026-10-11

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.2.0 → 8.3.0 (minor)

## [8.7.0] - 2026-10-09

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.17.1 → 41.18.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.11.1 → 3.12.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.11.1 → 3.12.1 (minor)

## [8.6.0] - 2026-10-06

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.17.0 → 41.17.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.11.0 → 3.11.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.11.0 → 3.11.1 (patch)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.1.3 → 8.2.0 (minor)

## [8.5.0] - 2026-10-05

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.14.0 → 41.17.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.10.0 → 3.11.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.10.0 → 3.11.0 (minor)

## [8.4.1] - 2026-10-02

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.1.1 → 8.1.3 (patch)

## [8.4.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.13.0 → 41.14.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.8.0 → 3.10.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.8.0 → 3.10.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.5.0 → 11.7.0 (minor)

## [8.3.0] - 2026-10-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.10.0 → 41.13.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.7.0 → 3.8.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.7.0 → 3.8.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.1.0 → 8.1.1 (patch)

## [8.2.0] - 2026-09-27

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.6.0 → 3.7.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.6.0 → 3.7.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.4.0 → 11.5.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 8.0.0 → 8.1.0 (minor)

## [8.1.0] - 2026-09-24

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.9.0 → 41.10.0 (minor)

## [8.0.0] - 2026-09-23

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.8.0 → 41.9.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.5.0 → 3.6.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.5.0 → 3.6.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.3.0 → 11.4.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 7.0.0 → 8.0.0 (major)

## [7.0.0] - 2026-09-22

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.7.0 → 41.8.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.7.0 → 7.0.0 (major)

## [6.6.0] - 2026-09-17

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.5.1 → 41.7.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.4.0 → 3.5.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.4.0 → 3.5.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.2.0 → 11.3.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.6.1 → 6.7.0 (minor)

## [6.5.0] - 2026-09-16

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.3.0 → 41.5.1 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.2.0 → 3.4.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.2.0 → 3.4.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.1.0 → 11.2.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.6.0 → 6.6.1 (patch)

## [6.4.0] - 2026-09-15

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.2.0 → 41.3.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 3.1.0 → 3.2.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 3.1.0 → 3.2.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 11.0.0 → 11.1.0 (minor)
- **com.microsoft.playwright:playwright**: 1.62.0 → 1.63.0 (minor)

## [6.3.1] - 2026-09-15

### Fixed
- `start.sh` no longer leaves the handbook empty: it uploads the pages of the new `example-docs/handbook/` folder for the system `jme` and waits until the handbook is published.

## [6.3.0] - 2026-09-15

### Added
- A second documentation site, `handbook`, served below `/site/handbook/` and published without an architecture model.
- The handbook in the site suite: left alone by the import, published by an operator and by an upload naming it, kept apart from the default site, with its own colour scheme and search.
- An upload for a site the instance does not configure, refused with `UNKNOWN_SITE`.

## [6.2.0] - 2026-09-14

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 41.1.0 → 41.2.0 (minor)

## [6.1.0] - 2026-09-14

### Added
- Uploaded HTML microsites: the upload rules, serving from the bucket with the sandbox, and the files on the object storage.
- The microsite in the browser: framed in the site's navigation, opaque origin, storage through the shim, `?path=` and the height message.
- Raw HTML in an uploaded page shown as text, and an uploaded SVG served sandboxed.
- System and library documentation uploaded and published beside the component documentation.
- Search over uploaded Markdown and microsite content, narrowed by the source chips.
- Removing a microsite: its files gone at once, its page with the next build.

### Changed
- Runs against doc service 3.1.0, which publishes uploaded HTML as microsites.

## [6.0.0] - 2026-09-13

### Dependencies
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.10.0 → 11.0.0 (major)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.5.0 → 6.6.0 (minor)

## [5.1.0] - 2026-09-12

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.4.1 → 6.5.0 (minor)

## [5.0.0] - 2026-09-11

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.13.0 → 41.1.0 (major)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.4.0 → 6.4.1 (patch)

## [4.3.0] - 2026-09-11

### Added

- **The documentation a team uploads is published, and the integration test reads it off the site.** The whole
  way is driven end to end: the pipeline uploads a set, the part carrying its system is built, and the page is
  then read at its route in every environment tree - with its body unchanged and the provenance the doc service
  generated under it. It is verified here rather than against a deployed instance because this example publishes
  the stubbed landscape alone, so a build takes seconds and can be waited for.
- **A component the architecture model does not hold is published from its upload alone**, which is what lets a
  team document something before anything of it is deployed. The second set the test uploads documents
  `jme-doc-upstream-stub` - a module of this example that is deployed nowhere, so no importer can see it.
- **The uploaded set carries a picture beside its page**, and the test follows it from the published page to the
  file the site serves and compares the bytes. It is over the 10 KB below which Docusaurus inlines an image into
  the page, so it is published as a file of its own - the way a screenshot goes.
- **An upload whose set would not be published is refused** with `422` and `STRUCTURE_INVALID`, carrying the
  same findings the advisory validation endpoint answers with. The structure endpoint now saves a round trip
  rather than being the only thing that keeps a misfiled page off the site.

### Changed

- The lifecycle rule of the bucket expires an upload's bundle after **21 days** instead of 15, following the
  retention the doc service documents. And it still selects on `jeap-doc-content=upload` alone: the current
  documentation carries `jeap-doc-content=current` and **may not be expired by age at any value** - it is the
  only copy of what a team wrote, and a set that is a year old is a component nobody has had to touch.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service**: 2.1.0 → 2.2.0 (minor)

## [4.2.0] - 2026-09-11

### Added

- **`./start.sh` runs the whole example**: it checks the machine, builds, starts the containers and the three
  services, imports the architecture repository, waits until every part of the site is published and opens the
  documentation in a browser. Every step either succeeds or stops with what failed and where to look.
- **The runtime views have something in them.** The upstream stub answers for a reaction observer as well, out
  of the same landscape: two reactions forming a chain across the two systems, projected onto the three
  replication indexes and the graphs behind them, behind the `jme_@reactions_#read` role the real observer
  requires. Configured under `jeap.doc.reactions` with a client registration of its own.

### Changed

- **All four environments of the site read a model**, each of them from the one upstream stub, so every tree
  carries the landscape instead of only `dev` - and the main environment at the site root is no longer empty.
- The stubbed landscape has a second event, `OrdersOrderPlacedEvent`, which is what the first of the two
  reactions answers with the second.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service**: 2.0.0 → 2.1.0 (minor)

## [4.1.0] - 2026-09-10

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.11.0 → 40.13.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.3.0 → 6.4.0 (minor)

## [4.0.1] - 2026-09-10

### Added

- **The example generates documentation.** A new module, `jme-doc-upstream-stub`, answers the `/docs-api` of an
  architecture repository over a landscape of two systems of two components each, so the doc service imports a
  model and publishes the arc42 trees generated from it - the context views, the messages, the REST APIs.
- The integration test drives the whole chain: an operator asks for the import, the import asks for every part
  of the site, the parts are published, and the pages are then read **in a real browser** - the one place a
  rendered diagram and the search can be seen at all.

### Changed

- One part of the site is generated at a time (`jeap.doc.build.max-concurrent-parts`), and
  `jeap.doc.build.node-modules-directory` is absolute: the search indexer symlinks it, so a relative path
  leaves the index without pagefind.

## [4.0.0] - 2026-09-10

### Changed

- The site is published as **one build per part** - the shell plus one per system - so it is asked for and read
  per part; this example configures no architecture repository, so its site is the shell alone.
- The bucket has **no lifecycle rule over the generated sites** any more: what a part serves keeps the date of
  the build that last changed it, so an age rule would expire live documentation.

### Added

- The integration test drives `POST /api/uploads/docs/validation`, which says whether a path tree would be
  accepted before the ZIP exists.
- The site has a search again, in the navbar and at `/search`, scoped to the environment the reader is in.

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.10.1 → 40.11.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 1.3.0 → 2.0.0 (major)
- **ch.admin.bit.jeap:jeap-doc-site**: 1.3.0 → 2.0.0 (major)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.9.0 → 10.10.0 (minor)

## [3.3.1] - 2026-09-08

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.10.0 → 40.10.1 (patch)

## [3.3.0] - 2026-09-07

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.9.2 → 40.10.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 1.2.0 → 1.3.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 1.2.0 → 1.3.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.8.0 → 10.9.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.2.2 → 6.3.0 (minor)

## [3.2.0] - 2026-09-04

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.9.0 → 40.9.2 (patch)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 1.1.1 → 1.2.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-site**: 1.1.1 → 1.2.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.2.1 → 6.2.2 (patch)

## [3.1.0] - 2026-09-03

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.7.0 → 40.9.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 1.1.0 → 1.1.1 (patch)
- **ch.admin.bit.jeap:jeap-doc-site**: 1.1.0 → 1.1.1 (patch)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.7.0 → 10.8.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.2.0 → 6.2.1 (patch)

## [3.0.0] - 2026-09-02

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.6.0 → 40.7.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 0.5.0 → 1.1.0 (major)
- **ch.admin.bit.jeap:jeap-doc-site**: 0.5.0 → 1.1.0 (major)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.5.0 → 10.7.0 (minor)

## [2.10.0] - 2026-09-01

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.1 → 40.6.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.4.0 → 10.5.0 (minor)

## [2.9.1] - 2026-08-31

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.5.0 → 40.5.1 (patch)

## [2.9.0] - 2026-08-30

### Dependencies
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.1.0 → 6.2.0 (minor)

## [2.8.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.3.0 → 10.4.0 (minor)

## [2.7.0] - 2026-08-28

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.4.0 → 40.5.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.2.0 → 10.3.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.0.1 → 6.1.0 (minor)

## [2.6.0] - 2026-08-28

### Added

- The example generates and serves the documentation site. This needs **Node 24** on the machine: the Maven build
  installs the site template's dependencies with `npm ci`, and the doc service does not start without them - see
  [Running the example on a developer machine](docs/local-development.md).
- A `jme-doc-operator` client holding `jme_@sites_#admin` and `jme_@sites_#read`, which may ask for a site to be
  published and read what the generator has been doing.
- The site the instance publishes, `jeap.doc.sites.default.title`, and the origin it is published under,
  `jeap.doc.publication.url`.
- A lifecycle rule expiring the generated sites, on the tag `jeap-doc-content=site`, next to the one for the
  uploaded bundles.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 0.4.0 → 0.5.0 (minor)

## [2.5.0] - 2026-08-27

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.2.0 → 40.4.0 (minor)

## [2.4.0] - 2026-08-26

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 0.3.0 → 0.4.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.1.0 → 10.2.0 (minor)

## [2.3.0] - 2026-08-25

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.1.0 → 40.2.0 (minor)

## [2.2.0] - 2026-08-25

### Changed

- The example follows the upload API of the doc service 0.3.0: the endpoint is
  **`PUT /api/uploads/docs/{uploadId}`**, a stored bundle is answered with `201`, `Content-Length` is mandatory,
  and the upload id is the idempotency key - repeating a request under it answers `200` with the same upload.
- `DocServiceExampleIT` covers the repetition of an upload, a different documentation set under a used upload
  id, an upload with a mistyped parameter, an upload announcing no size, reading the state of an upload back
  with `GET /api/uploads/docs/{uploadId}`, and the bundle lying in the object storage under the id of the
  upload, tagged for the lifecycle rule.
- The compose setup creates the lifecycle rule expiring the uploaded bundles together with the bucket, and the
  instance spells out the housekeeping of the uploads that the rule belongs to.

### Dependencies
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 0.2.0 → 0.3.0 (minor)

## [2.1.0] - 2026-08-24

### Dependencies
- **ch.admin.bit.jeap:jeap-spring-boot-parent**: 40.0.0 → 40.1.0 (minor)
- **ch.admin.bit.jeap:jeap-doc-service-instance**: 0.1.0 → 0.2.0 (minor)
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 10.0.0 → 10.1.0 (minor)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 6.0.0 → 6.0.1 (patch)

## [2.0.0] - 2026-08-21

### Dependencies
- **ch.admin.bit.jeap:jeap-oauth-mock-server**: 9.1.0 → 10.0.0 (major)
- **ch.admin.bit.jeap.jme:jme-spring-boot-integration-test**: 5.15.0 → 6.0.0 (major)

## [1.0.0] - 2026-08-21

### Added

- Initial version of the JME doc service example: an instance of the jEAP Doc Service, an instance of the jEAP
  OAuth mock server issuing the tokens of the doc pipelines, a docker compose setup with the database and the
  object storage, and an integration test uploading a documentation set end to end.
