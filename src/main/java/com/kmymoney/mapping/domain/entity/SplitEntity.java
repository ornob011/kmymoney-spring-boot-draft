package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinColumns;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Entity
@Table(name = "splits")
public class SplitEntity {
    @EmbeddedId
    private SplitId splitId;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("transactionId")
    @JoinColumn(name = "transaction_id", nullable = false)
    private TransactionEntity transaction;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "account_id", nullable = false)
    private AccountEntity account;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payee_id")
    private PayeeEntity payee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cost_center_id")
    private CostCenterEntity costCenter;

    @Column(name = "shares", precision = 24, scale = 10)
    private BigDecimal shares;

    @Column(name = "value", precision = 24, scale = 10)
    private BigDecimal value;

    @Column(name = "price", precision = 24, scale = 10)
    private BigDecimal price;

    @Column(name = "memo", columnDefinition = "TEXT")
    private String memo;

    @Column(name = "reconcile_flag", length = 64)
    private String reconcileFlag;

    @Column(name = "reconcile_date")
    private LocalDate reconcileDate;

    @Column(name = "action", length = 128)
    private String action;

    @Column(name = "number", length = 128)
    private String number;

    @Column(name = "bank_id", length = 255)
    private String bankId;

    @Column(name = "matched_transaction_payload", columnDefinition = "jsonb")
    private String matchedTransactionPayload;

    @Column(name = "version", nullable = false)
    private Long version;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
            name = "split_tags",
            joinColumns = {
                    @JoinColumn(name = "transaction_id", referencedColumnName = "transaction_id"),
                    @JoinColumn(name = "split_id", referencedColumnName = "id")
            },
            inverseJoinColumns = @JoinColumn(name = "tag_id", referencedColumnName = "id")
    )
    private Set<TagEntity> tags = new HashSet<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(
            name = "split_kvp",
            joinColumns = {
                    @JoinColumn(name = "transaction_id", referencedColumnName = "transaction_id"),
                    @JoinColumn(name = "split_id", referencedColumnName = "id")
            }
    )
    @MapKeyColumn(name = "k", length = 128)
    @Column(name = "v", columnDefinition = "TEXT")
    private Map<String, String> kvp = new HashMap<>();

    public SplitId getSplitId() { return splitId; }
    public void setSplitId(SplitId splitId) { this.splitId = splitId; }
    public TransactionEntity getTransaction() { return transaction; }
    public void setTransaction(TransactionEntity transaction) { this.transaction = transaction; }
    public AccountEntity getAccount() { return account; }
    public void setAccount(AccountEntity account) { this.account = account; }
    public PayeeEntity getPayee() { return payee; }
    public void setPayee(PayeeEntity payee) { this.payee = payee; }
    public CostCenterEntity getCostCenter() { return costCenter; }
    public void setCostCenter(CostCenterEntity costCenter) { this.costCenter = costCenter; }
    public BigDecimal getShares() { return shares; }
    public void setShares(BigDecimal shares) { this.shares = shares; }
    public BigDecimal getValue() { return value; }
    public void setValue(BigDecimal value) { this.value = value; }
    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
    public String getMemo() { return memo; }
    public void setMemo(String memo) { this.memo = memo; }
    public String getReconcileFlag() { return reconcileFlag; }
    public void setReconcileFlag(String reconcileFlag) { this.reconcileFlag = reconcileFlag; }
    public LocalDate getReconcileDate() { return reconcileDate; }
    public void setReconcileDate(LocalDate reconcileDate) { this.reconcileDate = reconcileDate; }
    public String getAction() { return action; }
    public void setAction(String action) { this.action = action; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getBankId() { return bankId; }
    public void setBankId(String bankId) { this.bankId = bankId; }
    public String getMatchedTransactionPayload() { return matchedTransactionPayload; }
    public void setMatchedTransactionPayload(String matchedTransactionPayload) { this.matchedTransactionPayload = matchedTransactionPayload; }
    public Long getVersion() { return version; }
    public void setVersion(Long version) { this.version = version; }
    public Set<TagEntity> getTags() { return tags; }
    public void setTags(Set<TagEntity> tags) { this.tags = tags; }
    public Map<String, String> getKvp() { return kvp; }
    public void setKvp(Map<String, String> kvp) { this.kvp = kvp; }
}
