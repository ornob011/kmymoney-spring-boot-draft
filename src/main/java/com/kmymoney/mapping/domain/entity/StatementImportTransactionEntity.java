package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "statement_import_transactions")
public class StatementImportTransactionEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "statement_import_id", nullable = false)
    private StatementImportEntity statementImport;

    @Column(name = "date_posted")
    private LocalDate datePosted;

    @Column(name = "date_processed")
    private LocalDate dateProcessed;

    @Column(name = "payee", length = 255)
    private String payee;

    @Column(name = "memo", columnDefinition = "TEXT")
    private String memo;

    @Column(name = "number", length = 128)
    private String number;

    @Column(name = "bank_id", length = 255)
    private String bankId;

    @Column(name = "amount", precision = 24, scale = 10)
    private BigDecimal amount;

    @Column(name = "reconcile_state", length = 64)
    private String reconcileState;

    @Column(name = "action", length = 64)
    private String action;

    @Column(name = "shares", precision = 24, scale = 10)
    private BigDecimal shares;

    @Column(name = "share_denominator", precision = 24, scale = 10)
    private BigDecimal shareDenominator;

    @Column(name = "fees", precision = 24, scale = 10)
    private BigDecimal fees;

    @Column(name = "price", precision = 24, scale = 10)
    private BigDecimal price;

    @Column(name = "interest_category", length = 255)
    private String interestCategory;

    @Column(name = "brokerage_account", length = 255)
    private String brokerageAccount;

    @Column(name = "security_id", length = 64)
    private String securityId;

    @Column(name = "symbol", length = 128)
    private String symbol;

    @Column(name = "security", length = 255)
    private String security;

    @OneToMany(mappedBy = "statementTransaction", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<StatementImportSplitEntity> splits = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public StatementImportEntity getStatementImport() { return statementImport; }
    public void setStatementImport(StatementImportEntity statementImport) { this.statementImport = statementImport; }
    public LocalDate getDatePosted() { return datePosted; }
    public void setDatePosted(LocalDate datePosted) { this.datePosted = datePosted; }
    public LocalDate getDateProcessed() { return dateProcessed; }
    public void setDateProcessed(LocalDate dateProcessed) { this.dateProcessed = dateProcessed; }
    public String getPayee() { return payee; }
    public void setPayee(String payee) { this.payee = payee; }
    public String getMemo() { return memo; }
    public void setMemo(String memo) { this.memo = memo; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getBankId() { return bankId; }
    public void setBankId(String bankId) { this.bankId = bankId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getReconcileState() { return reconcileState; }
    public void setReconcileState(String reconcileState) { this.reconcileState = reconcileState; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public BigDecimal getShares() { return shares; }
    public void setShares(BigDecimal shares) { this.shares = shares; }
    public BigDecimal getShareDenominator() { return shareDenominator; }
    public void setShareDenominator(BigDecimal shareDenominator) { this.shareDenominator = shareDenominator; }
    public BigDecimal getFees() { return fees; }
    public void setFees(BigDecimal fees) { this.fees = fees; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getInterestCategory() { return interestCategory; }
    public void setInterestCategory(String interestCategory) { this.interestCategory = interestCategory; }
    public String getBrokerageAccount() { return brokerageAccount; }
    public void setBrokerageAccount(String brokerageAccount) { this.brokerageAccount = brokerageAccount; }
    public String getSecurityId() { return securityId; }
    public void setSecurityId(String securityId) { this.securityId = securityId; }
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public String getSecurity() { return security; }
    public void setSecurity(String security) { this.security = security; }
    public List<StatementImportSplitEntity> getSplits() { return splits; }
    public void setSplits(List<StatementImportSplitEntity> splits) { this.splits = splits; }
}
