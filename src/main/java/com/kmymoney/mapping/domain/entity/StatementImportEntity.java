package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "statement_imports")
public class StatementImportEntity extends BaseEntity {
    @Column(name = "account_name", length = 255)
    private String accountName;

    @Column(name = "account_number", length = 128)
    private String accountNumber;

    @Column(name = "bank_code", length = 128)
    private String bankCode;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id")
    private AccountEntity account;

    @Column(name = "currency", length = 64)
    private String currency;

    @Column(name = "date_begin")
    private LocalDate dateBegin;

    @Column(name = "date_end")
    private LocalDate dateEnd;

    @Column(name = "closing_balance", precision = 24, scale = 10)
    private BigDecimal closingBalance;

    @Column(name = "statement_type", length = 64)
    private String statementType;

    @Column(name = "skip_category_matching", nullable = false)
    private boolean skipCategoryMatching;

    @OneToMany(mappedBy = "statementImport", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<StatementImportTransactionEntity> transactions = new ArrayList<>();

    @OneToMany(mappedBy = "statementImport", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<StatementImportPriceEntity> prices = new ArrayList<>();

    @OneToMany(mappedBy = "statementImport", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<StatementImportSecurityEntity> securities = new ArrayList<>();

    public String getAccountName() { return accountName; }
    public void setAccountName(String accountName) { this.accountName = accountName; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getBankCode() { return bankCode; }
    public void setBankCode(String bankCode) { this.bankCode = bankCode; }
    public AccountEntity getAccount() { return account; }
    public void setAccount(AccountEntity account) { this.account = account; }
    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }
    public LocalDate getDateBegin() { return dateBegin; }
    public void setDateBegin(LocalDate dateBegin) { this.dateBegin = dateBegin; }
    public LocalDate getDateEnd() { return dateEnd; }
    public void setDateEnd(LocalDate dateEnd) { this.dateEnd = dateEnd; }
    public BigDecimal getClosingBalance() { return closingBalance; }
    public void setClosingBalance(BigDecimal closingBalance) { this.closingBalance = closingBalance; }
    public String getStatementType() { return statementType; }
    public void setStatementType(String statementType) { this.statementType = statementType; }
    public boolean isSkipCategoryMatching() { return skipCategoryMatching; }
    public void setSkipCategoryMatching(boolean skipCategoryMatching) { this.skipCategoryMatching = skipCategoryMatching; }
    public List<StatementImportTransactionEntity> getTransactions() { return transactions; }
    public void setTransactions(List<StatementImportTransactionEntity> transactions) { this.transactions = transactions; }
    public List<StatementImportPriceEntity> getPrices() { return prices; }
    public void setPrices(List<StatementImportPriceEntity> prices) { this.prices = prices; }
    public List<StatementImportSecurityEntity> getSecurities() { return securities; }
    public void setSecurities(List<StatementImportSecurityEntity> securities) { this.securities = securities; }
}
