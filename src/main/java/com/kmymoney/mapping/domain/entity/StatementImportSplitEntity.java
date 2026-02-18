package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.math.BigDecimal;

@Entity
@Table(name = "statement_import_splits")
public class StatementImportSplitEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "statement_transaction_id", nullable = false)
    private StatementImportTransactionEntity statementTransaction;

    @Column(name = "category_name", length = 255)
    private String categoryName;

    @Column(name = "memo", columnDefinition = "TEXT")
    private String memo;

    @Column(name = "account_id", length = 64)
    private String accountId;

    @Column(name = "reconcile_state", length = 64)
    private String reconcileState;

    @Column(name = "amount", precision = 24, scale = 10)
    private BigDecimal amount;

    @Column(name = "tags", length = 512)
    private String tags;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public StatementImportTransactionEntity getStatementTransaction() { return statementTransaction; }
    public void setStatementTransaction(StatementImportTransactionEntity statementTransaction) { this.statementTransaction = statementTransaction; }
    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }
    public String getMemo() { return memo; }
    public void setMemo(String memo) { this.memo = memo; }
    public String getAccountId() { return accountId; }
    public void setAccountId(String accountId) { this.accountId = accountId; }
    public String getReconcileState() { return reconcileState; }
    public void setReconcileState(String reconcileState) { this.reconcileState = reconcileState; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public String getTags() { return tags; }
    public void setTags(String tags) { this.tags = tags; }
}
