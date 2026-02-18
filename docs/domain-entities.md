# KMyMoney Domain Entity Specification (Comprehensive)

## 1. Purpose

This document is a comprehensive domain-entity specification extracted from KMyMoney core model code.

It covers:

- Core persisted business entities in `kmymoney/mymoney`
- Child entities and value objects required to represent domain behavior
- Import aggregate entities (`MyMoneyStatement` and nested records)
- Entity relationships, cardinalities, foreign-key semantics, and invariants

This document is intended to be implementation-ready for backend/domain modeling.

## 2. Authoritative Sources

Primary extraction sources:

- `kmymoney/mymoney/storage/storageenums.h`
- `kmymoney/mymoney/mymoneyfile.h`
- `kmymoney/mymoney/mymoneyobject.h`
- `kmymoney/mymoney/mymoneyobject_p.h`
- `kmymoney/mymoney/mymoneykeyvaluecontainer.h`
- `kmymoney/mymoney/mymoneykeyvaluecontainer_p.h`
- `kmymoney/mymoney/mymoneyaccount.h`
- `kmymoney/mymoney/mymoneyaccount_p.h`
- `kmymoney/mymoney/mymoneyaccountloan.h`
- `kmymoney/mymoney/mymoneyaccountloan.cpp`
- `kmymoney/mymoney/mymoneyinstitution.h`
- `kmymoney/mymoney/mymoneyinstitution_p.h`
- `kmymoney/mymoney/mymoneypayee.h`
- `kmymoney/mymoney/mymoneypayee_p.h`
- `kmymoney/mymoney/mymoneypayeeidentifiercontainer.h`
- `kmymoney/mymoney/payeeidentifier/payeeidentifier.h`
- `kmymoney/mymoney/payeeidentifier/payeeidentifierdata.h`
- `kmymoney/mymoney/mymoneytag.h`
- `kmymoney/mymoney/mymoneytag_p.h`
- `kmymoney/mymoney/mymoneycostcenter.h`
- `kmymoney/mymoney/mymoneycostcenter.cpp`
- `kmymoney/mymoney/mymoneytransaction.h`
- `kmymoney/mymoney/mymoneytransaction_p.h`
- `kmymoney/mymoney/mymoneysplit.h`
- `kmymoney/mymoney/mymoneysplit_p.h`
- `kmymoney/mymoney/mymoneyschedule.h`
- `kmymoney/mymoney/mymoneyschedule_p.h`
- `kmymoney/mymoney/mymoneysecurity.h`
- `kmymoney/mymoney/mymoneysecurity_p.h`
- `kmymoney/mymoney/mymoneyprice.h`
- `kmymoney/mymoney/mymoneyprice.cpp`
- `kmymoney/mymoney/mymoneybudget.h`
- `kmymoney/mymoney/mymoneybudget_p.h`
- `kmymoney/mymoney/mymoneyreport.h`
- `kmymoney/mymoney/mymoneyreport_p.h`
- `kmymoney/mymoney/mymoneytransactionfilter.h`
- `kmymoney/mymoney/onlinejob.h`
- `kmymoney/mymoney/onlinejob_p.h`
- `kmymoney/mymoney/mymoneystatement.h`

## 3. Entity Taxonomy

### 3.1 Aggregate roots

- Account (`MyMoneyAccount`)
- Institution (`MyMoneyInstitution`)
- Payee (`MyMoneyPayee`)
- Tag (`MyMoneyTag`)
- CostCenter (`MyMoneyCostCenter`)
- Transaction (`MyMoneyTransaction`)
- Schedule (`MyMoneySchedule`)
- Security (`MyMoneySecurity`)
- Price (`MyMoneyPrice`)
- Budget (`MyMoneyBudget`)
- Report (`MyMoneyReport`)
- OnlineJob (`onlineJob`)
- StatementImport (`MyMoneyStatement`)

### 3.2 Child entities / owned objects

- Split (`MyMoneySplit`) owned by `MyMoneyTransaction`
- BudgetAccountGroup (`MyMoneyBudget::AccountGroup`) owned by `MyMoneyBudget`
- BudgetPeriod (`MyMoneyBudget::PeriodGroup`) owned by account group
- PayeeIdentifier (`payeeIdentifier`) owned by `MyMoneyPayee`
- OnlineJobMessage (`onlineJobMessage`) owned by `onlineJob`
- StatementTransaction (`MyMoneyStatement::Transaction`) owned by `MyMoneyStatement`
- StatementSplit (`MyMoneyStatement::Split`) owned by statement transaction
- StatementPrice (`MyMoneyStatement::Price`) owned by `MyMoneyStatement`
- StatementSecurity (`MyMoneyStatement::Security`) owned by `MyMoneyStatement`

### 3.3 Shared base abstractions

- `MyMoneyObject`: provides `id`
- `MyMoneyKeyValueContainer`: arbitrary key-value metadata map

## 4. Comprehensive Entity Definitions

## 4.1 Base: MyMoneyObject

Source:

- `kmymoney/mymoney/mymoneyobject.h`
- `kmymoney/mymoney/mymoneyobject_p.h`

| Field | Type    | Required                      | Notes                                  |
|-------|---------|-------------------------------|----------------------------------------|
| id    | QString | yes (for persisted instances) | Global string identity in engine scope |

## 4.2 Base: MyMoneyKeyValueContainer

Source:

- `kmymoney/mymoney/mymoneykeyvaluecontainer.h`
- `kmymoney/mymoney/mymoneykeyvaluecontainer_p.h`

| Field | Type                   | Required | Notes                   |
|-------|------------------------|----------|-------------------------|
| kvp   | QMap<QString, QString> | no       | Open-ended metadata map |

Used by:

- Account, Institution, Security, Schedule, Transaction, Split (and related classes)

## 4.3 Account (MyMoneyAccount)

Source:

- `kmymoney/mymoney/mymoneyaccount.h`
- `kmymoney/mymoney/mymoneyaccount_p.h`

### Identity and role

- Identity: `id`
- Role: financial ledger node (real account or category-like account), supports hierarchy and institution binding.

### Attributes

| Field                  | Type                      | Required | Notes                            |
|------------------------|---------------------------|----------|----------------------------------|
| accountType            | eMyMoney::Account::Type   | yes      | Domain account classification    |
| institutionId          | QString                   | no       | FK-like reference to institution |
| name                   | QString                   | yes      | User-visible name                |
| number                 | QString                   | no       | Institution account number       |
| description            | QString                   | no       | Free-text description            |
| lastModified           | QDate                     | no       | Last update date                 |
| openingDate            | QDate                     | no       | Creation/opening date            |
| lastReconciliationDate | QDate                     | no       | Last reconciled date             |
| childAccountIds        | QStringList               | no       | Child IDs in hierarchy           |
| parentAccountId        | QString                   | no       | Parent ID in hierarchy           |
| currencyId             | QString                   | no       | Security/currency ID             |
| balance                | MyMoneyMoney              | no       | Current account balance          |
| totalPostedValue       | MyMoneyMoney              | no       | Balance including subaccounts    |
| postedValue            | MyMoneyMoney              | no       | Balance excluding subaccounts    |
| onlineBankingSettings  | KVP map                   | no       | Online banking settings          |
| fraction               | int                       | no       | Numeric precision/fraction hint  |
| reconciliationHistory  | QMap<QDate, MyMoneyMoney> | no       | Historical reconciliation values |

### Relationships

- `institutionId -> MyMoneyInstitution (0..1)`
- `parentAccountId -> MyMoneyAccount (0..1)`
- `childAccountIds -> MyMoneyAccount (0..*)`
- `currencyId -> MyMoneySecurity (0..1)`

### Invariants and behavior

- Account hierarchy is tree-structured by parent/children IDs.
- Core APIs enforce integrity via `MyMoneyFile::addAccount`, `modifyAccount`, `removeAccount`, and `reparentAccount` in
  `kmymoney/mymoney/mymoneyfile.h`.

## 4.4 Loan Account Facade (MyMoneyAccountLoan)

Source:

- `kmymoney/mymoney/mymoneyaccountloan.h`
- `kmymoney/mymoney/mymoneyaccountloan.cpp`

This is a specialized account facade over `MyMoneyAccount` using KVP keys.

Key KVP-backed logical fields:

- `loan-amount`
- `ir-YYYY-MM-DD` (interest rate history)
- `interest-calculation`
- `interest-nextchange`
- `interest-changeFrequency`
- `schedule`
- `fixed-interest`
- `final-payment`
- `term`
- `periodic-payment`
- `compoundingFrequency`
- `payee`

References introduced by facade private collection:

- `payee -> MyMoneyPayee`
- `schedule -> MyMoneySchedule`

## 4.5 Institution (MyMoneyInstitution)

Source:

- `kmymoney/mymoney/mymoneyinstitution.h`
- `kmymoney/mymoney/mymoneyinstitution_p.h`

| Field      | Type        | Required | Notes              |
|------------|-------------|----------|--------------------|
| name       | QString     | yes      | Institution name   |
| town/city  | QString     | no       | Location           |
| street     | QString     | no       | Street             |
| postcode   | QString     | no       | Postal code        |
| telephone  | QString     | no       | Phone              |
| manager    | QString     | no       | Contact person     |
| bankcode   | QString     | no       | Routing/sort code  |
| accountIds | QStringList | no       | Linked account IDs |
| kvp        | map         | no       | Extra metadata     |

Relationship:

- Institution `1 -> 0..*` Accounts via `accountIds` and account `institutionId`.

## 4.6 Payee (MyMoneyPayee)

Source:

- `kmymoney/mymoney/mymoneypayee.h`
- `kmymoney/mymoney/mymoneypayee_p.h`
- `kmymoney/mymoney/mymoneypayeeidentifiercontainer.h`

| Field              | Type                   | Required | Notes                           |
|--------------------|------------------------|----------|---------------------------------|
| name               | QString                | yes      | Payee name                      |
| address            | QString                | no       | Postal address                  |
| city               | QString                | no       | City                            |
| state              | QString                | no       | State/region                    |
| postcode           | QString                | no       | Postal code                     |
| telephone          | QString                | no       | Phone                           |
| email              | QString                | no       | Email                           |
| notes              | QString                | no       | Notes                           |
| idPattern          | QString                | no       | Matching regex pattern          |
| urlTemplate        | QString                | no       | URL template                    |
| matchingEnabled    | bool                   | no       | Matching mode enabled           |
| usingMatchKey      | bool                   | no       | Use explicit key list           |
| matchKeyIgnoreCase | bool                   | no       | Case-insensitive matching       |
| matchKey           | QString                | no       | Semicolon-separated keys        |
| defaultAccountId   | QString                | no       | Default account/category        |
| reference          | QString                | no       | External address-book reference |
| payeeIdentifiers   | QList<payeeIdentifier> | no       | Owned identifiers               |

Relationships:

- `defaultAccountId -> MyMoneyAccount (0..1)`
- Payee `1 -> 0..*` PayeeIdentifier

## 4.7 PayeeIdentifier (payeeIdentifier)

Source:

- `kmymoney/mymoney/payeeidentifier/payeeidentifier.h`
- `kmymoney/mymoney/payeeidentifier/payeeidentifierdata.h`

| Field   | Type              | Required         | Notes                                    |
|---------|-------------------|------------------|------------------------------------------|
| localId | unsigned int      | no               | Local container-level ID                 |
| iid     | QString           | yes when present | Type discriminator (`payeeIdentifierId`) |
| payload | subclass-specific | yes when present | Plugin-defined fields                    |

Characteristics:

- Polymorphic data object
- Not a `MyMoneyObject`
- Owned by payee container

## 4.8 Tag (MyMoneyTag)

Source:

- `kmymoney/mymoney/mymoneytag.h`
- `kmymoney/mymoney/mymoneytag_p.h`

| Field  | Type    | Required | Notes                                         |
|--------|---------|----------|-----------------------------------------------|
| name   | QString | yes      | Tag label                                     |
| closed | bool    | no       | Hidden from transaction selection when closed |
| color  | QColor  | no       | Visual color                                  |
| notes  | QString | no       | Notes                                         |

Relationship:

- Referenced by split tag ID list.

## 4.9 CostCenter (MyMoneyCostCenter)

Source:

- `kmymoney/mymoney/mymoneycostcenter.h`
- `kmymoney/mymoney/mymoneycostcenter.cpp`

| Field | Type    | Required | Notes                 |
|-------|---------|----------|-----------------------|
| name  | QString | yes      | Cost center name/code |

Relationship:

- Referenced by split `costCenterId`.

## 4.10 Transaction (MyMoneyTransaction)

Source:

- `kmymoney/mymoney/mymoneytransaction.h`
- `kmymoney/mymoney/mymoneytransaction_p.h`

| Field       | Type                | Required | Notes                           |
|-------------|---------------------|----------|---------------------------------|
| entryDate   | QDate               | no       | Data entry date                 |
| postDate    | QDate               | yes      | Booking date                    |
| memo        | QString             | no       | Transaction memo                |
| splits      | QList<MyMoneySplit> | yes      | Owned split collection          |
| commodityId | QString             | no       | Base security/currency          |
| bankID      | QString             | no       | Deprecated at transaction level |
| kvp         | map                 | no       | Extra metadata                  |

Relationships:

- Transaction `1 -> 1..*` Split
- `commodityId -> MyMoneySecurity (0..1)`

Behavior notes:

- Split IDs auto-generated (`Sxxxx`).
- Transfer/investment semantics inferred from split-account combinations in `MyMoneyFile` logic.

## 4.11 Split (MyMoneySplit)

Source:

- `kmymoney/mymoney/mymoneysplit.h`
- `kmymoney/mymoney/mymoneysplit_p.h`

| Field              | Type                   | Required           | Notes                           |
|--------------------|------------------------|--------------------|---------------------------------|
| id                 | QString                | yes in transaction | Split-scoped ID                 |
| payeeId            | QString                | no                 | Payee reference                 |
| tagIdList          | QList<QString>         | no                 | Tag references                  |
| accountId          | QString                | yes                | Account reference               |
| costCenterId       | QString                | no                 | Cost center reference           |
| shares             | MyMoneyMoney           | no                 | Share quantity                  |
| value              | MyMoneyMoney           | no                 | Monetary value                  |
| price              | MyMoneyMoney           | no                 | Explicit price override         |
| memo               | QString                | no                 | Split memo                      |
| reconcileFlag      | eMyMoney::Split::State | no                 | Reconciliation status           |
| reconcileDate      | QDate                  | no                 | Reconciliation date             |
| action             | QString                | no                 | Action string/investment action |
| number             | QString                | no                 | Check/reference number          |
| bankID             | QString                | no                 | Statement duplicate detection   |
| transactionId      | QString                | no                 | Back-reference transaction ID   |
| matchedTransaction | MyMoneyTransaction     | no                 | Imported match snapshot         |
| isMatched          | bool                   | no                 | Match-state flag                |
| kvp                | map                    | no                 | Extra metadata                  |

Relationships:

- `accountId -> MyMoneyAccount (1)`
- `payeeId -> MyMoneyPayee (0..1)`
- `costCenterId -> MyMoneyCostCenter (0..1)`
- `tagIdList -> MyMoneyTag (0..*)`

## 4.12 Schedule (MyMoneySchedule)

Source:

- `kmymoney/mymoney/mymoneyschedule.h`
- `kmymoney/mymoney/mymoneyschedule_p.h`

| Field                | Type               | Required | Notes                         |
|----------------------|--------------------|----------|-------------------------------|
| occurrence           | enum               | yes      | Frequency unit                |
| occurrenceMultiplier | int                | yes      | Frequency multiplier          |
| type                 | enum               | yes      | Schedule type                 |
| startDate            | QDate              | no       | Start date                    |
| paymentType          | enum               | yes      | Payment mechanism             |
| fixed                | bool               | no       | Amount fixed or variable      |
| transaction          | MyMoneyTransaction | yes      | Embedded transaction template |
| endDate              | QDate              | no       | Optional end date             |
| lastDayInMonth       | bool               | no       | Last-day monthly mode         |
| autoEnter            | bool               | no       | Auto-post setting             |
| lastPayment          | QDate              | no       | Last execution date           |
| name                 | QString            | yes      | Name                          |
| recordedPayments     | QList<QDate>       | no       | Historical execution markers  |
| weekendOption        | enum               | no       | Weekend date handling         |
| kvp                  | map                | no       | Extra metadata                |

Relationships:

- Schedule `1 -> 1` Transaction template (which itself owns splits).

## 4.13 Security (MyMoneySecurity)

Source:

- `kmymoney/mymoney/mymoneysecurity.h`
- `kmymoney/mymoney/mymoneysecurity_p.h`

| Field                   | Type                     | Required | Notes                            |
|-------------------------|--------------------------|----------|----------------------------------|
| name                    | QString                  | yes      | Name                             |
| tradingSymbol           | QString                  | no       | Symbol/ticker                    |
| tradingMarket           | QString                  | no       | Exchange/market                  |
| tradingCurrencyId       | QString                  | no       | Currency security ID             |
| securityType            | enum                     | yes      | Security/currency classification |
| smallestCashFraction    | int                      | yes      | Cash precision unit              |
| smallestAccountFraction | int                      | yes      | Account precision unit           |
| pricePrecision          | int                      | yes      | Quote precision                  |
| roundingMethod          | AlkValue::RoundingMethod | yes      | Rounding method                  |
| kvp                     | map                      | no       | Extra metadata                   |

Relationship:

- `tradingCurrencyId -> MyMoneySecurity (0..1)`

Note:

- Currency is represented as a security type variant.

## 4.14 Price (MyMoneyPrice)

Source:

- `kmymoney/mymoney/mymoneyprice.h`
- `kmymoney/mymoney/mymoneyprice.cpp`

| Field          | Type         | Required | Notes           |
|----------------|--------------|----------|-----------------|
| fromSecurityId | QString      | yes      | Base security   |
| toSecurityId   | QString      | yes      | Quote security  |
| date           | QDate        | yes      | Effective date  |
| rate           | MyMoneyMoney | yes      | Conversion rate |
| inverseRate    | MyMoneyMoney | derived  | Cached inverse  |
| source         | QString      | no       | Price source    |

Relationships:

- `fromSecurityId -> MyMoneySecurity`
- `toSecurityId -> MyMoneySecurity`

Natural key candidate:

- `(fromSecurityId, toSecurityId, date)`

## 4.15 Budget (MyMoneyBudget)

Source:

- `kmymoney/mymoney/mymoneybudget.h`
- `kmymoney/mymoney/mymoneybudget_p.h`

### Budget root fields

| Field    | Type                        | Required | Notes                  |
|----------|-----------------------------|----------|------------------------|
| name     | QString                     | yes      | Budget name            |
| start    | QDate                       | yes      | Budget start/year      |
| accounts | QMap<QString, AccountGroup> | no       | AccountId keyed groups |

### BudgetAccountGroup fields

| Field             | Type                     | Required | Notes                      |
|-------------------|--------------------------|----------|----------------------------|
| id                | QString                  | yes      | Account ID                 |
| budgetSubaccounts | bool                     | no       | Include children           |
| budgetLevel       | enum                     | yes      | Yearly/monthly granularity |
| budgetType        | eMyMoney::Account::Type  | yes      | Type semantics             |
| periods           | QMap<QDate, PeriodGroup> | no       | Date keyed budget periods  |

### BudgetPeriod fields

| Field     | Type         | Required | Notes           |
|-----------|--------------|----------|-----------------|
| startDate | QDate        | yes      | Period start    |
| amount    | MyMoneyMoney | yes      | Budgeted amount |

Relationship:

- Budget `1 -> 0..*` AccountGroup
- AccountGroup `1 -> 0..*` PeriodGroup
- AccountGroup references `MyMoneyAccount` by account ID

## 4.16 Report (MyMoneyReport)

Source:

- `kmymoney/mymoney/mymoneyreport.h`
- `kmymoney/mymoney/mymoneyreport_p.h`
- `kmymoney/mymoney/mymoneytransactionfilter.h`

Report is both report configuration and transaction filter.

### Core identity and descriptive fields

- `name`, `comment`, `group`

### Core report behavior fields (non-exhaustive categories, exhaustive from private structure)

- Structure/layout: `reportType`, `rowType`, `columnType`, `columnsAreDays`, `queryColumns`
- Date/data locks: `dateLock`, `dataLock`, `evaluationDate`, `isStaticEvaluation`
- Display options: totals flags, chart options, labels precision, log axis, negative expense handling
- Inclusion flags:
    - schedules
- transfers
- budget actuals
- unused accounts
- forecast
- moving average
- price and average price
- investments / loans only
- tax filter
- favorite
- hide transactions
- account group filtering
- Settlement and capital gains options
- Budget linkage: `budgetId`

### Filter-owned references

Collected from filter state and budget link:

- Account IDs
- Category IDs (also account IDs in KMyMoney semantics)
- Payee IDs
- Tag IDs
- Optional Budget ID

Relationships:

- Report `0..1 -> Budget`
- Report `0..* -> Account`
- Report `0..* -> Payee`
- Report `0..* -> Tag`
- Report `0..* -> Category(Account)`

## 4.17 OnlineJob (onlineJob)

Source:

- `kmymoney/mymoney/onlinejob.h`
- `kmymoney/mymoney/onlinejob_p.h`

| Field              | Type                    | Required       | Notes                      |
|--------------------|-------------------------|----------------|----------------------------|
| sendDateTime       | QDateTime               | no             | Sent timestamp             |
| bankAnswerDateTime | QDateTime               | no             | Bank answer timestamp      |
| bankAnswerState    | enum                    | no             | Bank answer state          |
| messageList        | QList<onlineJobMessage> | no             | Validation/log messages    |
| locked             | bool                    | no             | Concurrent processing lock |
| task               | onlineTask*             | yes when valid | Polymorphic task payload   |

Relationship:

- Logical responsible account derived by task (`responsibleAccount()`), mapping to `MyMoneyAccount`.

## 4.18 Statement Import Aggregate (MyMoneyStatement)

Source:

- `kmymoney/mymoney/mymoneystatement.h`

### Statement root fields

| Field                | Type               | Required | Notes                   |
|----------------------|--------------------|----------|-------------------------|
| accountName          | QString            | no       | Imported account name   |
| accountNumber        | QString            | no       | Imported account number |
| bankCode             | QString            | no       | Imported bank code      |
| accountId            | QString            | no       | Resolved account ID     |
| currency             | QString            | no       | Statement currency      |
| dateBegin            | QDate              | no       | Coverage start          |
| dateEnd              | QDate              | no       | Coverage end            |
| closingBalance       | MyMoneyMoney       | no       | Closing balance         |
| type                 | enum               | no       | Statement type          |
| skipCategoryMatching | bool               | no       | Matching behavior flag  |
| transactions         | QList<Transaction> | no       | Imported transactions   |
| prices               | QList<Price>       | no       | Imported prices         |
| securities           | QList<Security>    | no       | Imported securities     |

### Statement.Transaction fields

| Field            | Type         | Required | Notes                     |
|------------------|--------------|----------|---------------------------|
| datePosted       | QDate        | no       | Value date                |
| dateProcessed    | QDate        | no       | Processing date           |
| payee            | QString      | no       | Raw payee text            |
| memo             | QString      | no       | Memo                      |
| number           | QString      | no       | Number/reference          |
| bankID           | QString      | no       | Bank transaction ID       |
| amount           | MyMoneyMoney | no       | Amount                    |
| reconcile        | enum         | no       | Reconcile flag            |
| action           | enum         | no       | Investment action         |
| shares           | MyMoneyMoney | no       | Shares                    |
| shareDenominator | MyMoneyMoney | no       | Share denominator         |
| fees             | MyMoneyMoney | no       | Fees                      |
| price            | MyMoneyMoney | no       | Price                     |
| interestCategory | QString      | no       | Interest category         |
| brokerageAccount | QString      | no       | Brokerage account name/id |
| securityId       | QString      | no       | Security ID               |
| symbol           | QString      | no       | Symbol                    |
| security         | QString      | no       | Security name             |
| splits           | QList<Split> | no       | Nested split entries      |

### Statement.Split fields

| Field        | Type         | Required | Notes                  |
|--------------|--------------|----------|------------------------|
| categoryName | QString      | no       | Imported category text |
| memo         | QString      | no       | Split memo             |
| accountId    | QString      | no       | Resolved account ID    |
| reconcile    | enum         | no       | Reconcile state        |
| amount       | MyMoneyMoney | no       | Split amount           |
| tags         | QString      | no       | Raw tag string         |

### Statement.Price fields

| Field      | Type         | Required | Notes                    |
|------------|--------------|----------|--------------------------|
| date       | QDate        | no       | Quote date               |
| sourceName | QString      | no       | Quote source             |
| security   | QString      | no       | Security identifier/text |
| currency   | QString      | no       | Currency identifier/text |
| amount     | MyMoneyMoney | no       | Price amount             |

### Statement.Security fields

| Field            | Type         | Required | Notes              |
|------------------|--------------|----------|--------------------|
| name             | QString      | no       | Security name      |
| symbol           | QString      | no       | Security symbol    |
| id               | QString      | no       | Security ID        |
| smallestFraction | MyMoneyMoney | no       | Precision/fraction |

## 5. Relationship Catalog (Comprehensive)

| Parent               | Child / Reference           | Cardinality                | Storage semantics                                               |
|----------------------|-----------------------------|----------------------------|-----------------------------------------------------------------|
| Institution          | Account                     | 1 to many                  | Account holds `institutionId` and institution lists account IDs |
| Account              | Account (self hierarchy)    | parent 0..1, children 0..* | Tree by `parentAccountId` + `accountList`                       |
| Account              | Security (currency)         | 0..1                       | `currencyId`                                                    |
| Transaction          | Split                       | 1..*                       | Embedded/owned split list                                       |
| Split                | Account                     | 1                          | `accountId`                                                     |
| Split                | Payee                       | 0..1                       | `payeeId`                                                       |
| Split                | CostCenter                  | 0..1                       | `costCenterId`                                                  |
| Split                | Tag                         | 0..*                       | `tagIdList`                                                     |
| Schedule             | Transaction(template)       | 1                          | Embedded transaction aggregate                                  |
| Security             | Security (trading currency) | 0..1                       | `tradingCurrency`                                               |
| Price                | Security (from)             | 1                          | `from`                                                          |
| Price                | Security (to)               | 1                          | `to`                                                            |
| Budget               | BudgetAccountGroup          | 0..*                       | Map keyed by accountId                                          |
| BudgetAccountGroup   | BudgetPeriod                | 0..*                       | Date keyed period map                                           |
| Report               | Budget                      | 0..1                       | `budgetId`                                                      |
| Report               | Account                     | 0..*                       | filter list                                                     |
| Report               | Category(Account)           | 0..*                       | filter list                                                     |
| Report               | Payee                       | 0..*                       | filter list                                                     |
| Report               | Tag                         | 0..*                       | filter list                                                     |
| Payee                | PayeeIdentifier             | 0..*                       | Owned polymorphic collection                                    |
| OnlineJob            | Account                     | 0..1 logical               | Derived via task responsible account                            |
| StatementImport      | StatementTransaction        | 0..*                       | Owned import records                                            |
| StatementTransaction | StatementSplit              | 0..*                       | Owned import records                                            |
| StatementImport      | StatementPrice              | 0..*                       | Owned import records                                            |
| StatementImport      | StatementSecurity           | 0..*                       | Owned import records                                            |

## 6. Domain Invariants and Constraints

- IDs are string-based across core `MyMoneyObject` entities.
- Transaction must have valid split-account references in engine operations (
  `MyMoneyFile::addTransaction/modifyTransaction`).
- Split is the carrier of most accounting references (account/payee/tag/cost center/reconciliation state).
- Budget is account-centric with per-period amounting.
- Report references are filter-level links, not direct ownership of referenced entities.
- Currency handling is unified under `MyMoneySecurity`.
- Online job task payload is polymorphic and plugin-dependent.
- Statement structures are import-focused and may be partially resolved (raw text plus optional account/security IDs).

## 7. Persistence Boundary Clarification

Entities in `eStorage::Reference` (`kmymoney/mymoney/storage/storageenums.h`) are canonical persisted references:

- Account
- Institution
- Payee
- Transaction
- Report
- Budget
- Schedule
- Security
- Currency
- Price
- Tag
- CostCenter

Additional important persisted/operational entities from model API:

- OnlineJob
- Split (as child persistence within transaction)
- PayeeIdentifier (as payee-owned child)

Import aggregate (separate domain boundary):

- MyMoneyStatement and nested structures

## 8. Implementation Readiness Notes

This document is exhaustive enough to:

- Build a relational model
- Build JPA entities with associations
- Create migration scripts
- Build data import pipelines from statement aggregates into ledger entities
