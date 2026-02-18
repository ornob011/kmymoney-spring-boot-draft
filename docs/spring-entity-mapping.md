# Spring Boot Entity Mapping Blueprint (Comprehensive)

## 1. Goal

Map KMyMoney domain entities into a production-grade Spring Boot + JPA model with clear table design, constraints, and persistence behavior.

This blueprint is decision-complete for implementation.

## 2. Target Stack and Standards

- Java 21+
- Spring Boot 3.x
- Spring Data JPA + Hibernate 6
- PostgreSQL 15+ (JSONB supported)
- Flyway for schema migrations

Conventions:

- Snake case table/column names
- Surrogate technical IDs only where KMyMoney has no stable global object ID
- Preserve KMyMoney string IDs on root entities (`VARCHAR`) for cross-system traceability
- Soft deletes not enabled by default (hard delete semantics)

## 3. Cross-Cutting Mapping Rules

### 3.1 Base class

Use mapped superclass:

- `BaseEntity`
  - `@Id @Column(name = "id", nullable = false, updatable = false, length = 64) String id`
  - `@Version Long version` (optimistic locking)

### 3.2 Common type mappings

- `QString -> String`
- `QDate -> LocalDate`
- `QDateTime -> OffsetDateTime`
- `MyMoneyMoney -> BigDecimal`
- Enum types -> `@Enumerated(EnumType.STRING)`
- KVP maps -> `@ElementCollection Map<String, String>`

### 3.3 Money strategy (`MyMoneyMoney`)

Recommended default:

- SQL type: `NUMERIC(24, 10)`
- Java: `BigDecimal`
- Normalization: strip trailing zeros at write boundary only if domain-safe
- Keep precision-wide enough for investments and exchange rates

### 3.4 KVP strategy

For entities extending `MyMoneyKeyValueContainer`:

- dedicated KVP table per root/child entity
- columns:
  - owner FK
  - `k VARCHAR(128)`
  - `v TEXT`
- composite PK: `(owner_id, k)`

## 4. Aggregate Design and Entity Boundaries

Aggregate roots:

- InstitutionEntity
- AccountEntity
- PayeeEntity
- TagEntity
- CostCenterEntity
- TransactionEntity
- ScheduleEntity
- SecurityEntity
- PriceEntity
- BudgetEntity
- ReportEntity
- OnlineJobEntity
- StatementImportEntity

Child entities:

- SplitEntity (owned by TransactionEntity)
- PayeeIdentifierEntity (owned by PayeeEntity)
- BudgetAccountGroupEntity (owned by BudgetEntity)
- BudgetPeriodEntity (owned by BudgetAccountGroupEntity)
- OnlineJobMessageEntity (owned by OnlineJobEntity)
- StatementImportTransactionEntity (owned by StatementImportEntity)
- StatementImportSplitEntity (owned by StatementImportTransactionEntity)
- StatementImportPriceEntity (owned by StatementImportEntity)
- StatementImportSecurityEntity (owned by StatementImportEntity)

## 5. Physical Schema Specification

## 5.1 institutions

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `town VARCHAR(255)`
- `street VARCHAR(255)`
- `postcode VARCHAR(64)`
- `telephone VARCHAR(64)`
- `manager VARCHAR(255)`
- `bankcode VARCHAR(64)`
- `version BIGINT NOT NULL`

Indexes:

- `idx_institutions_name (name)`

KVP table:

- `institution_kvp(institution_id, k, v)` PK `(institution_id, k)`

## 5.2 accounts

Columns:

- `id VARCHAR(64) PK`
- `account_type VARCHAR(64) NOT NULL`
- `institution_id VARCHAR(64) NULL FK institutions(id)`
- `parent_account_id VARCHAR(64) NULL FK accounts(id)`
- `name VARCHAR(255) NOT NULL`
- `number VARCHAR(128)`
- `description TEXT`
- `last_modified DATE`
- `opening_date DATE`
- `last_reconciliation_date DATE`
- `currency_id VARCHAR(64) NULL FK securities(id)`
- `balance NUMERIC(24, 10)`
- `total_posted_value NUMERIC(24, 10)`
- `posted_value NUMERIC(24, 10)`
- `fraction INTEGER`
- `version BIGINT NOT NULL`

Supplementary tables:

- `account_children(parent_id, child_id)` with unique `(parent_id, child_id)`
- `account_reconciliation_history(account_id, reconciliation_date, amount)` PK `(account_id, reconciliation_date)`

Indexes:

- `idx_accounts_institution_id`
- `idx_accounts_parent_account_id`
- `idx_accounts_currency_id`
- `idx_accounts_name`

KVP table:

- `account_kvp(account_id, k, v)` PK `(account_id, k)`

Cascade rules:

- Parent delete: restrict by default
- Institution delete: set null or restrict (recommend restrict)

## 5.3 payees

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `address VARCHAR(255)`
- `city VARCHAR(255)`
- `state VARCHAR(255)`
- `postcode VARCHAR(64)`
- `telephone VARCHAR(64)`
- `email VARCHAR(255)`
- `notes TEXT`
- `id_pattern VARCHAR(512)`
- `url_template VARCHAR(512)`
- `matching_enabled BOOLEAN NOT NULL DEFAULT FALSE`
- `using_match_key BOOLEAN NOT NULL DEFAULT FALSE`
- `match_key_ignore_case BOOLEAN NOT NULL DEFAULT TRUE`
- `match_key TEXT`
- `default_account_id VARCHAR(64) NULL FK accounts(id)`
- `reference VARCHAR(512)`
- `version BIGINT NOT NULL`

Indexes:

- `idx_payees_name`
- `idx_payees_default_account_id`

## 5.4 payee_identifiers

Columns:

- `id BIGSERIAL PK`
- `payee_id VARCHAR(64) NOT NULL FK payees(id)`
- `local_identifier_id BIGINT` (maps original `payeeIdentifier::id_t`)
- `type_iid VARCHAR(255) NOT NULL`
- `payload_json JSONB NOT NULL`
- `created_at TIMESTAMPTZ NOT NULL DEFAULT now()`

Constraints:

- unique `(payee_id, local_identifier_id)` where `local_identifier_id` not null

Indexes:

- `idx_payee_identifiers_payee_id`
- `idx_payee_identifiers_type_iid`

## 5.5 tags

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `closed BOOLEAN NOT NULL DEFAULT FALSE`
- `color VARCHAR(32)`
- `notes TEXT`
- `version BIGINT NOT NULL`

Indexes:

- `idx_tags_name`

## 5.6 cost_centers

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `version BIGINT NOT NULL`

Indexes:

- `idx_cost_centers_name`

## 5.7 securities

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `trading_symbol VARCHAR(128)`
- `trading_market VARCHAR(128)`
- `trading_currency_id VARCHAR(64) NULL FK securities(id)`
- `security_type VARCHAR(64) NOT NULL`
- `smallest_cash_fraction INTEGER NOT NULL`
- `smallest_account_fraction INTEGER NOT NULL`
- `price_precision INTEGER NOT NULL`
- `rounding_method VARCHAR(64) NOT NULL`
- `version BIGINT NOT NULL`

Indexes:

- `idx_securities_symbol`
- `idx_securities_type`
- `idx_securities_trading_currency_id`

KVP table:

- `security_kvp(security_id, k, v)` PK `(security_id, k)`

## 5.8 prices

Columns:

- `id BIGSERIAL PK`
- `from_security_id VARCHAR(64) NOT NULL FK securities(id)`
- `to_security_id VARCHAR(64) NOT NULL FK securities(id)`
- `price_date DATE NOT NULL`
- `rate NUMERIC(24, 10) NOT NULL`
- `source VARCHAR(255)`

Constraints:

- unique `(from_security_id, to_security_id, price_date)`
- check `from_security_id <> to_security_id`

Indexes:

- `idx_prices_from_to_date`
- `idx_prices_date`

## 5.9 transactions

Columns:

- `id VARCHAR(64) PK`
- `entry_date DATE`
- `post_date DATE NOT NULL`
- `memo TEXT`
- `commodity_id VARCHAR(64) NULL FK securities(id)`
- `bank_id VARCHAR(255)`
- `imported BOOLEAN NOT NULL DEFAULT FALSE`
- `version BIGINT NOT NULL`

Indexes:

- `idx_transactions_post_date`
- `idx_transactions_commodity_id`
- `idx_transactions_bank_id`

KVP table:

- `transaction_kvp(transaction_id, k, v)` PK `(transaction_id, k)`

## 5.10 splits

Columns:

- `id VARCHAR(64) NOT NULL`
- `transaction_id VARCHAR(64) NOT NULL FK transactions(id)`
- `account_id VARCHAR(64) NOT NULL FK accounts(id)`
- `payee_id VARCHAR(64) NULL FK payees(id)`
- `cost_center_id VARCHAR(64) NULL FK cost_centers(id)`
- `shares NUMERIC(24, 10)`
- `value NUMERIC(24, 10)`
- `price NUMERIC(24, 10)`
- `memo TEXT`
- `reconcile_flag VARCHAR(64)`
- `reconcile_date DATE`
- `action VARCHAR(128)`
- `number VARCHAR(128)`
- `bank_id VARCHAR(255)`
- `matched_transaction_payload JSONB`
- `version BIGINT NOT NULL`

Primary key:

- `(transaction_id, id)`

Indexes:

- `idx_splits_account_id`
- `idx_splits_payee_id`
- `idx_splits_cost_center_id`
- `idx_splits_bank_id`

Split-tags join:

- `split_tags(transaction_id, split_id, tag_id)`
- PK `(transaction_id, split_id, tag_id)`
- FK `(transaction_id, split_id) -> splits(transaction_id, id)`
- FK `tag_id -> tags(id)`

KVP table:

- `split_kvp(transaction_id, split_id, k, v)` PK `(transaction_id, split_id, k)`

## 5.11 schedules

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `occurrence VARCHAR(64) NOT NULL`
- `occurrence_multiplier INTEGER NOT NULL`
- `schedule_type VARCHAR(64) NOT NULL`
- `payment_type VARCHAR(64) NOT NULL`
- `start_date DATE`
- `end_date DATE`
- `fixed BOOLEAN NOT NULL DEFAULT FALSE`
- `last_day_in_month BOOLEAN NOT NULL DEFAULT FALSE`
- `auto_enter BOOLEAN NOT NULL DEFAULT FALSE`
- `last_payment DATE`
- `weekend_option VARCHAR(64)`
- `recorded_payments JSONB`
- `version BIGINT NOT NULL`

Template transaction options:

- Option A (recommended): `schedule_template_transactions` and `schedule_template_splits` tables
- Option B: `transaction_payload JSONB`

Recommended default:

- Option B for lower implementation complexity unless schedule templates need direct querying

KVP table:

- `schedule_kvp(schedule_id, k, v)` PK `(schedule_id, k)`

## 5.12 budgets

Budgets root:

- table `budgets`
- columns: `id, name, budget_start, version`

Budget account groups:

- table `budget_account_groups`
- columns:
  - `id BIGSERIAL PK`
  - `budget_id VARCHAR(64) NOT NULL FK budgets(id)`
  - `account_id VARCHAR(64) NOT NULL FK accounts(id)`
  - `budget_subaccounts BOOLEAN NOT NULL`
  - `budget_level VARCHAR(64) NOT NULL`
  - `budget_type VARCHAR(64) NOT NULL`
- unique `(budget_id, account_id)`

Budget periods:

- table `budget_periods`
- columns:
  - `id BIGSERIAL PK`
  - `budget_account_group_id BIGINT NOT NULL FK budget_account_groups(id)`
  - `period_start_date DATE NOT NULL`
  - `amount NUMERIC(24, 10) NOT NULL`
- unique `(budget_account_group_id, period_start_date)`

Indexes:

- `idx_budget_account_groups_budget_id`
- `idx_budget_account_groups_account_id`
- `idx_budget_periods_group_id`

## 5.13 reports

Columns:

- `id VARCHAR(64) PK`
- `name VARCHAR(255) NOT NULL`
- `comment TEXT`
- `group_name VARCHAR(255)`
- `report_type VARCHAR(64)`
- `row_type VARCHAR(64)`
- `column_type VARCHAR(64)`
- `query_columns VARCHAR(128)`
- `detail_level VARCHAR(64)`
- `investment_sum VARCHAR(64)`
- `date_lock VARCHAR(64)`
- `data_lock VARCHAR(64)`
- `account_group_filter BOOLEAN`
- `hide_transactions BOOLEAN`
- `convert_currency BOOLEAN`
- `favorite BOOLEAN`
- `tax BOOLEAN`
- `propagate_budget_difference BOOLEAN`
- `investments BOOLEAN`
- `loans BOOLEAN`
- `columns_are_days BOOLEAN`
- `chart_type VARCHAR(64)`
- `chart_palette VARCHAR(64)`
- `chart_data_labels BOOLEAN`
- `chart_ch_grid_lines BOOLEAN`
- `chart_sv_grid_lines BOOLEAN`
- `chart_by_default BOOLEAN`
- `chart_line_width INTEGER`
- `log_y_axis BOOLEAN`
- `neg_expenses BOOLEAN`
- `data_range_start VARCHAR(64)`
- `data_range_end VARCHAR(64)`
- `data_major_tick VARCHAR(64)`
- `data_minor_tick VARCHAR(64)`
- `y_labels_precision INTEGER`
- `include_schedules BOOLEAN`
- `include_transfers BOOLEAN`
- `include_budget_actuals BOOLEAN`
- `include_unused_accounts BOOLEAN`
- `show_row_totals BOOLEAN`
- `show_column_totals BOOLEAN`
- `include_forecast BOOLEAN`
- `include_moving_average BOOLEAN`
- `moving_average_days INTEGER`
- `include_price BOOLEAN`
- `include_average_price BOOLEAN`
- `mixed_time BOOLEAN`
- `current_date_column INTEGER`
- `settlement_period INTEGER`
- `evaluation_date DATE`
- `is_static_evaluation BOOLEAN`
- `show_stlt_capital_gains BOOLEAN`
- `budget_id VARCHAR(64) NULL FK budgets(id)`
- `skip_zero BOOLEAN`
- `modified BOOLEAN`
- `version BIGINT NOT NULL`

Filter join tables:

- `report_accounts(report_id, account_id)`
- `report_categories(report_id, account_id)`
- `report_payees(report_id, payee_id)`
- `report_tags(report_id, tag_id)`

PK for each join table:

- `(report_id, <fk>)`

Indexes:

- `idx_reports_budget_id`
- `idx_report_accounts_account_id`
- `idx_report_categories_account_id`
- `idx_report_payees_payee_id`
- `idx_report_tags_tag_id`

## 5.14 online_jobs

Columns:

- `id VARCHAR(64) PK`
- `send_date TIMESTAMPTZ`
- `bank_answer_date TIMESTAMPTZ`
- `bank_answer_state VARCHAR(64)`
- `locked BOOLEAN NOT NULL DEFAULT FALSE`
- `task_type VARCHAR(255)`
- `task_payload JSONB`
- `responsible_account_id VARCHAR(64) NULL FK accounts(id)`
- `version BIGINT NOT NULL`

Messages table:

- `online_job_messages`
- columns:
  - `id BIGSERIAL PK`
  - `online_job_id VARCHAR(64) NOT NULL FK online_jobs(id)`
  - `message_type VARCHAR(64)`
  - `sender VARCHAR(255)`
  - `message TEXT`
  - `error_code VARCHAR(128)`
  - `timestamp TIMESTAMPTZ`

Indexes:

- `idx_online_jobs_responsible_account_id`
- `idx_online_job_messages_online_job_id`

## 5.15 statement_imports

Root table:

- `statement_imports`
- columns:
  - `id VARCHAR(64) PK`
  - `account_name VARCHAR(255)`
  - `account_number VARCHAR(128)`
  - `bank_code VARCHAR(128)`
  - `account_id VARCHAR(64) NULL FK accounts(id)`
  - `currency VARCHAR(64)`
  - `date_begin DATE`
  - `date_end DATE`
  - `closing_balance NUMERIC(24, 10)`
  - `statement_type VARCHAR(64)`
  - `skip_category_matching BOOLEAN NOT NULL DEFAULT FALSE`
  - `version BIGINT NOT NULL`

Child tables:

- `statement_import_transactions`
- `statement_import_splits`
- `statement_import_prices`
- `statement_import_securities`

`statement_import_transactions` columns:

- `id BIGSERIAL PK`
- `statement_import_id VARCHAR(64) NOT NULL FK statement_imports(id)`
- `date_posted DATE`
- `date_processed DATE`
- `payee VARCHAR(255)`
- `memo TEXT`
- `number VARCHAR(128)`
- `bank_id VARCHAR(255)`
- `amount NUMERIC(24, 10)`
- `reconcile_state VARCHAR(64)`
- `action VARCHAR(64)`
- `shares NUMERIC(24, 10)`
- `share_denominator NUMERIC(24, 10)`
- `fees NUMERIC(24, 10)`
- `price NUMERIC(24, 10)`
- `interest_category VARCHAR(255)`
- `brokerage_account VARCHAR(255)`
- `security_id VARCHAR(64)`
- `symbol VARCHAR(128)`
- `security VARCHAR(255)`

`statement_import_splits` columns:

- `id BIGSERIAL PK`
- `statement_transaction_id BIGINT NOT NULL FK statement_import_transactions(id)`
- `category_name VARCHAR(255)`
- `memo TEXT`
- `account_id VARCHAR(64)`
- `reconcile_state VARCHAR(64)`
- `amount NUMERIC(24, 10)`
- `tags VARCHAR(512)`

`statement_import_prices` columns:

- `id BIGSERIAL PK`
- `statement_import_id VARCHAR(64) NOT NULL FK statement_imports(id)`
- `price_date DATE`
- `source_name VARCHAR(255)`
- `security VARCHAR(255)`
- `currency VARCHAR(64)`
- `amount NUMERIC(24, 10)`

`statement_import_securities` columns:

- `id BIGSERIAL PK`
- `statement_import_id VARCHAR(64) NOT NULL FK statement_imports(id)`
- `name VARCHAR(255)`
- `symbol VARCHAR(128)`
- `security_id VARCHAR(64)`
- `smallest_fraction NUMERIC(24, 10)`

Indexes:

- `idx_statement_import_transactions_statement_id`
- `idx_statement_import_splits_transaction_id`
- `idx_statement_import_prices_statement_id`
- `idx_statement_import_securities_statement_id`

## 6. JPA Association and Cascade Plan

Recommended defaults:

- Institution -> Accounts: no cascade delete (restrict)
- Account self-parent: no cascade delete (restrict)
- Transaction -> Splits: `cascade = ALL`, `orphanRemoval = true`
- Split -> Tags: many-to-many without cascade remove on tags
- Payee -> PayeeIdentifiers: `cascade = ALL`, `orphanRemoval = true`
- Budget -> AccountGroups -> Periods: `cascade = ALL`, `orphanRemoval = true`
- OnlineJob -> Messages: `cascade = ALL`, `orphanRemoval = true`
- StatementImport -> all children: `cascade = ALL`, `orphanRemoval = true`

Fetch defaults:

- `@ManyToOne`: LAZY
- `@OneToMany`: LAZY
- Explicit fetch joins in repository/service layer for read models

## 7. Enum Mapping Specification

Map as `EnumType.STRING` for readability and compatibility.

Examples:

- account type
- split reconcile state
- schedule type/occurrence/payment type/weekend option
- security type
- report row/column/type/chart settings
- online job sending state
- statement type and action enums

## 8. Repository Layer Design

Suggested repository boundaries:

- `AccountRepository`, `InstitutionRepository`, `PayeeRepository`, `TagRepository`, `CostCenterRepository`
- `TransactionRepository`, `SplitRepository`
- `SecurityRepository`, `PriceRepository`
- `ScheduleRepository`
- `BudgetRepository`
- `ReportRepository`
- `OnlineJobRepository`
- `StatementImportRepository`

Special query requirements:

- transaction list by account + date range
- account hierarchy navigation (CTE or recursive query if needed)
- price lookup by `(from, to, date)` nearest date
- report filter materialization with join tables

## 9. Validation Rules at Service Layer

- Transaction must contain at least one split and valid account references.
- Split sign consistency between `shares` and `value` where required.
- Price must have distinct `from` and `to` securities.
- Budget account groups must reference existing accounts.
- Report budget ID must reference existing budget when set.
- Online job lock semantics enforced before mutation/removal.

## 10. Migration Strategy

Migration phases:

1. Create static lookup and root tables (`institutions`, `securities`, `accounts`, `payees`, `tags`, `cost_centers`).
2. Create transactional tables (`transactions`, `splits`, KVP and join tables).
3. Create derived/config tables (`schedules`, `budgets`, `reports`).
4. Create online job tables.
5. Create statement import tables.
6. Add indexes, unique constraints, and validation checks.

Data loading order for imports:

- securities -> institutions -> accounts -> payees/tags/cost centers -> transactions/splits -> prices -> schedules -> budgets -> reports -> online jobs -> statement imports

## 11. Risk and Tradeoff Register

- Schedule template persistence:
  - JSON payload is simpler, but harder to query.
  - normalized template tables are more queryable, but larger schema.
- PayeeIdentifier polymorphism:
  - JSON payload avoids schema churn for plugin-specific types.
- MyMoneyMoney precision:
  - insufficient numeric scale can produce rounding loss.
- Account hierarchy operations:
  - recursive operations need careful transaction boundaries and FK constraints.

## 12. Recommended Defaults (Final)

- Keep KMyMoney string IDs as primary IDs on root entities.
- Store `MyMoneyMoney` as `NUMERIC(24,10)`.
- Use per-entity KVP tables.
- Use JSONB for polymorphic payloads (`payee_identifiers`, `online_jobs.task_payload`, optional schedule template payload).
- Keep strict FK constraints with restrictive deletes for financial integrity.
- Use optimistic locking (`@Version`) on all mutable aggregates.
