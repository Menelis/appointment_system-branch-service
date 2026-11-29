# Appointment System Branch Service

Centralized branch management and reference lookup service for the **Appointment Booking System** microservices ecosystem, built with Spring Boot. It manages branch setup and serves preloaded geographical and scheduling lookup data over [gRPC](https://grpc.io/), while securing RESTful management APIs as an OAuth2 Resource Server and sourcing externalized configuration and secrets from Spring Cloud Config Server and HashiCorp Vault.

## Capabilities & Architecture

* **Core Responsibilities:**
  * Setting up and managing service branches
  * Acting as a lookup provider for preloaded reference data:
    * **Provinces:** Province where a branch is located
    * **Cities:** City under the province where a branch is located
    * **Slots:** Predefined appointment booking time windows (e.g., `08:00 - 09:00`, `09:00 - 10:00`, etc.)
* **Security & Persistence:**
  * Secured as an OAuth2 Resource Server via Spring Security (`spring-boot-starter-oauth2-resource-server`).
  * Persists branch and lookup data in PostgreSQL using Spring Data JDBC (`spring-boot-starter-data-jdbc`) with Jakarta Bean Validation (`spring-boot-starter-validation`) and MapStruct (`1.6.3`) for object mapping.
* **Database Migrations & Reference Data:**
  * Database schemas and preloaded lookup tables (provinces, cities, and appointment slots) are versioned and managed using [Flyway](https://www.red-gate.com/products/flyway/).
* **Inter-Service Communication:**
  * Downstream or peer services requiring branch, location, or slot lookup data from this service must act as clients communicating over the [gRPC](https://grpc.io/) protocol.

---

## Tech Stack & Dependencies

* **Java:** 25
* **Spring Boot:** 4.1.2
* **Spring Cloud:** 2025.1.4 (`spring-cloud-starter-config`, `spring-cloud-starter-vault-config`)
* **Security & Auth:** Spring Security, OAuth2 Resource Server (`spring-boot-starter-oauth2-resource-server`)
* **Database & Migrations:** PostgreSQL, Spring Data JDBC (`spring-boot-starter-data-jdbc`), [Flyway](https://www.red-gate.com/products/flyway/) (`flyway-database-postgresql`), H2 (test scope)
* **Web, Mapping & RPC:** Spring WebMVC (`spring-boot-starter-webmvc`), Bean Validation (`spring-boot-starter-validation`), MapStruct (`1.6.3`), [gRPC](https://grpc.io/) Server (`spring-boot-starter-grpc-server`)
* **API Documentation:** SpringDoc OpenAPI (`springdoc-openapi-starter-webmvc-ui` 3.2.0)
* **Observability:** Spring Boot Actuator (`spring-boot-starter-actuator`)
* **Internal Shared Libraries:**
  * `co.appointment.shared:appointment-system-shared:1.0.0`
  * `za.co:code-format:1.0.0`
* **Build & Code Quality:**
  * Maven (`spring-boot-maven-plugin`)
  * Checkstyle (`maven-checkstyle-plugin` 3.6.0 with `custom_check_style.xml`)
  * Spotless (`spotless-maven-plugin` 3.10.4 with Palantir Java Format 2.102.0 and POM sorting)

---

## Configuration Overview

* **Application Name:** `@project.artifactId@` (resolved via Maven resource filtering, e.g., `branch-service`)
* **Server Port:** `9002` (`http://localhost:9002`)
* **Config Server URI:** `http://localhost:8888` (`spring.config.import: configserver:http://localhost:8888`)
* **HashiCorp Vault:**
  * **URI:** `http://localhost:8200`
  * **Authentication:** `TOKEN` (`${VAULT_TOKEN}`)
  * **KV Backend:** `secret` (`default-context` and `application-name` disabled/empty in favor of explicit `spring.config.import` paths)
  * **Vault Paths Imported:**
    * `vault://secret/appointment-system/shared/dev` (loads `db_password`)
* **API Documentation & Observability Endpoints:**
  * Swagger UI: `http://localhost:9002/swagger-ui.html`
  * OpenAPI Specification: `http://localhost:9002/v3/api-docs`
  * Actuator Health: `http://localhost:9002/actuator/health`

---

## Prerequisites

* JDK 25+
* Maven 3.9+ (or Maven Wrapper)
* Running instance of **Spring Cloud Config Server** (`http://localhost:8888`)
* Running instance of **HashiCorp Vault** (`http://localhost:8200`) with the following required KV secret loaded:
  * `db_password` at `secret/appointment-system/shared/dev`
* Running instance of **PostgreSQL**
* Access to internal Maven artifacts (`co.appointment.shared:appointment-system-shared` and `za.co:code-format`)

---

## Environment Variables

Before starting the server, configure the following required environment variables:

| Variable | Required | Example Value | Description |
| :--- | :---: | :--- | :--- |
| `SPRING_PROFILES_ACTIVE` | Yes | `default` | Active Spring profile(s) for the branch service. |
| `SPRING_CLOUD_CONFIG_LABEL` | Yes | `dev` | Git branch/label used by Spring Cloud Config Server to load the configuration. |
| `VAULT_TOKEN` | Yes | `hvs.xxxxxxxxxxxxxxxxxxxx` | Authentication token used to read secrets from HashiCorp Vault. |

---

## Running the Application

The service runs on port **`9002`**.

### Windows
```shell
SET SPRING_PROFILES_ACTIVE=default
SET SPRING_CLOUD_CONFIG_LABEL=dev
SET VAULT_TOKEN=hvs.xxxxxxxxxxxxxxxxxxxx

mvn spring-boot:run
```

### Linux / macOS
```shell
export SPRING_PROFILES_ACTIVE=default
export SPRING_CLOUD_CONFIG_LABEL=dev
export VAULT_TOKEN=hvs.xxxxxxxxxxxxxxxxxxxx
mvn spring-boot:run
```