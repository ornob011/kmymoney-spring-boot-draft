# Spring Boot Mapping Skeleton

This folder contains a generated Spring Boot/JPA persistence skeleton for the KMyMoney domain extraction.

## Contents

- `src/main/java/com/kmymoney/mapping/domain/entity/`
  - JPA entities for core, child, and import aggregates
- `src/main/resources/db/migration/V1__init.sql`
  - Initial Flyway migration for PostgreSQL

## Notes

- Entities are field-access JPA classes with explicit table/column mappings.
- Most enum-like domain values are mapped as `String` columns to keep compatibility flexible.
- Monetary values are mapped to `NUMERIC(24,10)`.
- KVP structures are mapped to dedicated `*_kvp` tables.
- This is a schema/entity baseline and does not include repositories/services/controllers yet.

## Next wiring steps

1. Add a Spring Boot module `pom.xml` or `build.gradle` with `spring-boot-starter-data-jpa`, `flyway-core`, and PostgreSQL driver.
2. Set `spring.flyway.locations=classpath:db/migration`.
3. Add repositories for each aggregate root.
4. Add service-layer validations for accounting invariants.
