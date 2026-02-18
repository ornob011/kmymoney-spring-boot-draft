-- Comprehensive initial schema for KMyMoney Spring mapping

CREATE TABLE institutions (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    town VARCHAR(255),
    street VARCHAR(255),
    postcode VARCHAR(64),
    telephone VARCHAR(64),
    manager VARCHAR(255),
    bankcode VARCHAR(64),
    version BIGINT NOT NULL
);

CREATE TABLE securities (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    trading_symbol VARCHAR(128),
    trading_market VARCHAR(128),
    trading_currency_id VARCHAR(64),
    security_type VARCHAR(64) NOT NULL,
    smallest_cash_fraction INTEGER NOT NULL,
    smallest_account_fraction INTEGER NOT NULL,
    price_precision INTEGER NOT NULL,
    rounding_method VARCHAR(64) NOT NULL,
    version BIGINT NOT NULL,
    CONSTRAINT fk_securities_trading_currency
      FOREIGN KEY (trading_currency_id) REFERENCES securities(id)
);

CREATE TABLE accounts (
    id VARCHAR(64) PRIMARY KEY,
    account_type VARCHAR(64) NOT NULL,
    institution_id VARCHAR(64),
    parent_account_id VARCHAR(64),
    currency_id VARCHAR(64),
    name VARCHAR(255) NOT NULL,
    number VARCHAR(128),
    description TEXT,
    last_modified DATE,
    opening_date DATE,
    last_reconciliation_date DATE,
    balance NUMERIC(24,10),
    total_posted_value NUMERIC(24,10),
    posted_value NUMERIC(24,10),
    fraction INTEGER,
    version BIGINT NOT NULL,
    CONSTRAINT fk_accounts_institution
      FOREIGN KEY (institution_id) REFERENCES institutions(id),
    CONSTRAINT fk_accounts_parent
      FOREIGN KEY (parent_account_id) REFERENCES accounts(id),
    CONSTRAINT fk_accounts_currency
      FOREIGN KEY (currency_id) REFERENCES securities(id)
);

CREATE TABLE account_reconciliation_history (
    account_id VARCHAR(64) NOT NULL,
    reconciliation_date DATE NOT NULL,
    amount NUMERIC(24,10) NOT NULL,
    PRIMARY KEY (account_id, reconciliation_date),
    CONSTRAINT fk_arh_account
      FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE payees (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(255),
    city VARCHAR(255),
    state VARCHAR(255),
    postcode VARCHAR(64),
    telephone VARCHAR(64),
    email VARCHAR(255),
    notes TEXT,
    id_pattern VARCHAR(512),
    url_template VARCHAR(512),
    matching_enabled BOOLEAN NOT NULL DEFAULT FALSE,
    using_match_key BOOLEAN NOT NULL DEFAULT FALSE,
    match_key_ignore_case BOOLEAN NOT NULL DEFAULT TRUE,
    match_key TEXT,
    default_account_id VARCHAR(64),
    reference VARCHAR(512),
    version BIGINT NOT NULL,
    CONSTRAINT fk_payees_default_account
      FOREIGN KEY (default_account_id) REFERENCES accounts(id)
);

CREATE TABLE payee_identifiers (
    id BIGSERIAL PRIMARY KEY,
    payee_id VARCHAR(64) NOT NULL,
    local_identifier_id BIGINT,
    type_iid VARCHAR(255) NOT NULL,
    payload_json JSONB NOT NULL,
    created_at TIMESTAMPTZ NOT NULL DEFAULT now(),
    CONSTRAINT fk_payee_identifiers_payee
      FOREIGN KEY (payee_id) REFERENCES payees(id)
);

CREATE UNIQUE INDEX uq_payee_identifiers_payee_local
    ON payee_identifiers(payee_id, local_identifier_id)
    WHERE local_identifier_id IS NOT NULL;

CREATE TABLE tags (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    closed BOOLEAN NOT NULL DEFAULT FALSE,
    color VARCHAR(32),
    notes TEXT,
    version BIGINT NOT NULL
);

CREATE TABLE cost_centers (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    version BIGINT NOT NULL
);

CREATE TABLE transactions (
    id VARCHAR(64) PRIMARY KEY,
    entry_date DATE,
    post_date DATE NOT NULL,
    memo TEXT,
    commodity_id VARCHAR(64),
    bank_id VARCHAR(255),
    imported BOOLEAN NOT NULL DEFAULT FALSE,
    version BIGINT NOT NULL,
    CONSTRAINT fk_transactions_commodity
      FOREIGN KEY (commodity_id) REFERENCES securities(id)
);

CREATE TABLE splits (
    transaction_id VARCHAR(64) NOT NULL,
    id VARCHAR(64) NOT NULL,
    account_id VARCHAR(64) NOT NULL,
    payee_id VARCHAR(64),
    cost_center_id VARCHAR(64),
    shares NUMERIC(24,10),
    value NUMERIC(24,10),
    price NUMERIC(24,10),
    memo TEXT,
    reconcile_flag VARCHAR(64),
    reconcile_date DATE,
    action VARCHAR(128),
    number VARCHAR(128),
    bank_id VARCHAR(255),
    matched_transaction_payload JSONB,
    version BIGINT NOT NULL,
    PRIMARY KEY (transaction_id, id),
    CONSTRAINT fk_splits_transaction
      FOREIGN KEY (transaction_id) REFERENCES transactions(id),
    CONSTRAINT fk_splits_account
      FOREIGN KEY (account_id) REFERENCES accounts(id),
    CONSTRAINT fk_splits_payee
      FOREIGN KEY (payee_id) REFERENCES payees(id),
    CONSTRAINT fk_splits_cost_center
      FOREIGN KEY (cost_center_id) REFERENCES cost_centers(id)
);

CREATE TABLE split_tags (
    transaction_id VARCHAR(64) NOT NULL,
    split_id VARCHAR(64) NOT NULL,
    tag_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (transaction_id, split_id, tag_id),
    CONSTRAINT fk_split_tags_split
      FOREIGN KEY (transaction_id, split_id) REFERENCES splits(transaction_id, id),
    CONSTRAINT fk_split_tags_tag
      FOREIGN KEY (tag_id) REFERENCES tags(id)
);

CREATE TABLE schedules (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    occurrence VARCHAR(64) NOT NULL,
    occurrence_multiplier INTEGER NOT NULL,
    schedule_type VARCHAR(64) NOT NULL,
    payment_type VARCHAR(64) NOT NULL,
    start_date DATE,
    end_date DATE,
    fixed BOOLEAN NOT NULL DEFAULT FALSE,
    last_day_in_month BOOLEAN NOT NULL DEFAULT FALSE,
    auto_enter BOOLEAN NOT NULL DEFAULT FALSE,
    last_payment DATE,
    weekend_option VARCHAR(64),
    recorded_payments JSONB,
    transaction_payload JSONB,
    version BIGINT NOT NULL
);

CREATE TABLE prices (
    id BIGSERIAL PRIMARY KEY,
    from_security_id VARCHAR(64) NOT NULL,
    to_security_id VARCHAR(64) NOT NULL,
    price_date DATE NOT NULL,
    rate NUMERIC(24,10) NOT NULL,
    source VARCHAR(255),
    CONSTRAINT fk_prices_from FOREIGN KEY (from_security_id) REFERENCES securities(id),
    CONSTRAINT fk_prices_to FOREIGN KEY (to_security_id) REFERENCES securities(id),
    CONSTRAINT ck_prices_from_to CHECK (from_security_id <> to_security_id),
    CONSTRAINT uq_prices_from_to_date UNIQUE (from_security_id, to_security_id, price_date)
);

CREATE TABLE budgets (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    budget_start DATE NOT NULL,
    version BIGINT NOT NULL
);

CREATE TABLE budget_account_groups (
    id BIGSERIAL PRIMARY KEY,
    budget_id VARCHAR(64) NOT NULL,
    account_id VARCHAR(64) NOT NULL,
    budget_subaccounts BOOLEAN NOT NULL,
    budget_level VARCHAR(64) NOT NULL,
    budget_type VARCHAR(64) NOT NULL,
    CONSTRAINT fk_bag_budget FOREIGN KEY (budget_id) REFERENCES budgets(id),
    CONSTRAINT fk_bag_account FOREIGN KEY (account_id) REFERENCES accounts(id),
    CONSTRAINT uq_bag_budget_account UNIQUE (budget_id, account_id)
);

CREATE TABLE budget_periods (
    id BIGSERIAL PRIMARY KEY,
    budget_account_group_id BIGINT NOT NULL,
    period_start_date DATE NOT NULL,
    amount NUMERIC(24,10) NOT NULL,
    CONSTRAINT fk_budget_period_group FOREIGN KEY (budget_account_group_id) REFERENCES budget_account_groups(id),
    CONSTRAINT uq_budget_period_group_date UNIQUE (budget_account_group_id, period_start_date)
);

CREATE TABLE reports (
    id VARCHAR(64) PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    comment TEXT,
    group_name VARCHAR(255),
    report_type VARCHAR(64),
    row_type VARCHAR(64),
    column_type VARCHAR(64),
    query_columns VARCHAR(128),
    date_lock VARCHAR(64),
    data_lock VARCHAR(64),
    include_schedules BOOLEAN,
    include_transfers BOOLEAN,
    include_budget_actuals BOOLEAN,
    include_unused_accounts BOOLEAN,
    include_forecast BOOLEAN,
    evaluation_date DATE,
    budget_id VARCHAR(64),
    version BIGINT NOT NULL,
    CONSTRAINT fk_reports_budget FOREIGN KEY (budget_id) REFERENCES budgets(id)
);

CREATE TABLE report_accounts (
    report_id VARCHAR(64) NOT NULL,
    account_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (report_id, account_id),
    CONSTRAINT fk_report_accounts_report FOREIGN KEY (report_id) REFERENCES reports(id),
    CONSTRAINT fk_report_accounts_account FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE report_categories (
    report_id VARCHAR(64) NOT NULL,
    account_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (report_id, account_id),
    CONSTRAINT fk_report_categories_report FOREIGN KEY (report_id) REFERENCES reports(id),
    CONSTRAINT fk_report_categories_account FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE report_payees (
    report_id VARCHAR(64) NOT NULL,
    payee_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (report_id, payee_id),
    CONSTRAINT fk_report_payees_report FOREIGN KEY (report_id) REFERENCES reports(id),
    CONSTRAINT fk_report_payees_payee FOREIGN KEY (payee_id) REFERENCES payees(id)
);

CREATE TABLE report_tags (
    report_id VARCHAR(64) NOT NULL,
    tag_id VARCHAR(64) NOT NULL,
    PRIMARY KEY (report_id, tag_id),
    CONSTRAINT fk_report_tags_report FOREIGN KEY (report_id) REFERENCES reports(id),
    CONSTRAINT fk_report_tags_tag FOREIGN KEY (tag_id) REFERENCES tags(id)
);

CREATE TABLE online_jobs (
    id VARCHAR(64) PRIMARY KEY,
    send_date TIMESTAMPTZ,
    bank_answer_date TIMESTAMPTZ,
    bank_answer_state VARCHAR(64),
    locked BOOLEAN NOT NULL DEFAULT FALSE,
    task_type VARCHAR(255),
    task_payload JSONB,
    responsible_account_id VARCHAR(64),
    version BIGINT NOT NULL,
    CONSTRAINT fk_online_jobs_responsible_account FOREIGN KEY (responsible_account_id) REFERENCES accounts(id)
);

CREATE TABLE online_job_messages (
    id BIGSERIAL PRIMARY KEY,
    online_job_id VARCHAR(64) NOT NULL,
    message_type VARCHAR(64),
    sender VARCHAR(255),
    message TEXT,
    error_code VARCHAR(128),
    timestamp TIMESTAMPTZ,
    CONSTRAINT fk_online_job_messages_job FOREIGN KEY (online_job_id) REFERENCES online_jobs(id)
);

CREATE TABLE statement_imports (
    id VARCHAR(64) PRIMARY KEY,
    account_name VARCHAR(255),
    account_number VARCHAR(128),
    bank_code VARCHAR(128),
    account_id VARCHAR(64),
    currency VARCHAR(64),
    date_begin DATE,
    date_end DATE,
    closing_balance NUMERIC(24,10),
    statement_type VARCHAR(64),
    skip_category_matching BOOLEAN NOT NULL DEFAULT FALSE,
    version BIGINT NOT NULL,
    CONSTRAINT fk_statement_imports_account FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE statement_import_transactions (
    id BIGSERIAL PRIMARY KEY,
    statement_import_id VARCHAR(64) NOT NULL,
    date_posted DATE,
    date_processed DATE,
    payee VARCHAR(255),
    memo TEXT,
    number VARCHAR(128),
    bank_id VARCHAR(255),
    amount NUMERIC(24,10),
    reconcile_state VARCHAR(64),
    action VARCHAR(64),
    shares NUMERIC(24,10),
    share_denominator NUMERIC(24,10),
    fees NUMERIC(24,10),
    price NUMERIC(24,10),
    interest_category VARCHAR(255),
    brokerage_account VARCHAR(255),
    security_id VARCHAR(64),
    symbol VARCHAR(128),
    security VARCHAR(255),
    CONSTRAINT fk_statement_import_transactions_root FOREIGN KEY (statement_import_id) REFERENCES statement_imports(id)
);

CREATE TABLE statement_import_splits (
    id BIGSERIAL PRIMARY KEY,
    statement_transaction_id BIGINT NOT NULL,
    category_name VARCHAR(255),
    memo TEXT,
    account_id VARCHAR(64),
    reconcile_state VARCHAR(64),
    amount NUMERIC(24,10),
    tags VARCHAR(512),
    CONSTRAINT fk_statement_import_splits_tx FOREIGN KEY (statement_transaction_id) REFERENCES statement_import_transactions(id)
);

CREATE TABLE statement_import_prices (
    id BIGSERIAL PRIMARY KEY,
    statement_import_id VARCHAR(64) NOT NULL,
    price_date DATE,
    source_name VARCHAR(255),
    security VARCHAR(255),
    currency VARCHAR(64),
    amount NUMERIC(24,10),
    CONSTRAINT fk_statement_import_prices_root FOREIGN KEY (statement_import_id) REFERENCES statement_imports(id)
);

CREATE TABLE statement_import_securities (
    id BIGSERIAL PRIMARY KEY,
    statement_import_id VARCHAR(64) NOT NULL,
    name VARCHAR(255),
    symbol VARCHAR(128),
    security_id VARCHAR(64),
    smallest_fraction NUMERIC(24,10),
    CONSTRAINT fk_statement_import_securities_root FOREIGN KEY (statement_import_id) REFERENCES statement_imports(id)
);

CREATE TABLE institution_kvp (
    institution_id VARCHAR(64) NOT NULL,
    k VARCHAR(128) NOT NULL,
    v TEXT,
    PRIMARY KEY (institution_id, k),
    CONSTRAINT fk_institution_kvp_root FOREIGN KEY (institution_id) REFERENCES institutions(id)
);

CREATE TABLE security_kvp (
    security_id VARCHAR(64) NOT NULL,
    k VARCHAR(128) NOT NULL,
    v TEXT,
    PRIMARY KEY (security_id, k),
    CONSTRAINT fk_security_kvp_root FOREIGN KEY (security_id) REFERENCES securities(id)
);

CREATE TABLE account_kvp (
    account_id VARCHAR(64) NOT NULL,
    k VARCHAR(128) NOT NULL,
    v TEXT,
    PRIMARY KEY (account_id, k),
    CONSTRAINT fk_account_kvp_root FOREIGN KEY (account_id) REFERENCES accounts(id)
);

CREATE TABLE transaction_kvp (
    transaction_id VARCHAR(64) NOT NULL,
    k VARCHAR(128) NOT NULL,
    v TEXT,
    PRIMARY KEY (transaction_id, k),
    CONSTRAINT fk_transaction_kvp_root FOREIGN KEY (transaction_id) REFERENCES transactions(id)
);

CREATE TABLE split_kvp (
    transaction_id VARCHAR(64) NOT NULL,
    split_id VARCHAR(64) NOT NULL,
    k VARCHAR(128) NOT NULL,
    v TEXT,
    PRIMARY KEY (transaction_id, split_id, k),
    CONSTRAINT fk_split_kvp_root FOREIGN KEY (transaction_id, split_id) REFERENCES splits(transaction_id, id)
);

CREATE TABLE schedule_kvp (
    schedule_id VARCHAR(64) NOT NULL,
    k VARCHAR(128) NOT NULL,
    v TEXT,
    PRIMARY KEY (schedule_id, k),
    CONSTRAINT fk_schedule_kvp_root FOREIGN KEY (schedule_id) REFERENCES schedules(id)
);

CREATE INDEX idx_institutions_name ON institutions(name);
CREATE INDEX idx_accounts_institution_id ON accounts(institution_id);
CREATE INDEX idx_accounts_parent_account_id ON accounts(parent_account_id);
CREATE INDEX idx_accounts_currency_id ON accounts(currency_id);
CREATE INDEX idx_accounts_name ON accounts(name);
CREATE INDEX idx_payees_name ON payees(name);
CREATE INDEX idx_payees_default_account_id ON payees(default_account_id);
CREATE INDEX idx_tags_name ON tags(name);
CREATE INDEX idx_cost_centers_name ON cost_centers(name);
CREATE INDEX idx_securities_symbol ON securities(trading_symbol);
CREATE INDEX idx_securities_type ON securities(security_type);
CREATE INDEX idx_transactions_post_date ON transactions(post_date);
CREATE INDEX idx_transactions_bank_id ON transactions(bank_id);
CREATE INDEX idx_splits_account_id ON splits(account_id);
CREATE INDEX idx_splits_payee_id ON splits(payee_id);
CREATE INDEX idx_splits_bank_id ON splits(bank_id);
CREATE INDEX idx_prices_from_to_date ON prices(from_security_id, to_security_id, price_date);
CREATE INDEX idx_report_accounts_account_id ON report_accounts(account_id);
CREATE INDEX idx_report_categories_account_id ON report_categories(account_id);
CREATE INDEX idx_report_payees_payee_id ON report_payees(payee_id);
CREATE INDEX idx_report_tags_tag_id ON report_tags(tag_id);
CREATE INDEX idx_online_jobs_responsible_account_id ON online_jobs(responsible_account_id);
CREATE INDEX idx_online_job_messages_online_job_id ON online_job_messages(online_job_id);
CREATE INDEX idx_statement_import_transactions_statement_id ON statement_import_transactions(statement_import_id);
CREATE INDEX idx_statement_import_splits_transaction_id ON statement_import_splits(statement_transaction_id);
CREATE INDEX idx_statement_import_prices_statement_id ON statement_import_prices(statement_import_id);
CREATE INDEX idx_statement_import_securities_statement_id ON statement_import_securities(statement_import_id);
