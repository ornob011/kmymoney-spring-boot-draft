package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Entity
@Table(name = "transactions")
public class TransactionEntity extends BaseEntity {
    @Column(name = "entry_date")
    private LocalDate entryDate;

    @Column(name = "post_date", nullable = false)
    private LocalDate postDate;

    @Column(name = "memo", columnDefinition = "TEXT")
    private String memo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "commodity_id")
    private SecurityEntity commodity;

    @Column(name = "bank_id", length = 255)
    private String bankId;

    @Column(name = "imported", nullable = false)
    private boolean imported;

    @OneToMany(mappedBy = "transaction", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<SplitEntity> splits = new HashSet<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "transaction_kvp", joinColumns = @JoinColumn(name = "transaction_id"))
    @MapKeyColumn(name = "k", length = 128)
    @Column(name = "v", columnDefinition = "TEXT")
    private Map<String, String> kvp = new HashMap<>();

    public LocalDate getEntryDate() { return entryDate; }
    public void setEntryDate(LocalDate entryDate) { this.entryDate = entryDate; }
    public LocalDate getPostDate() { return postDate; }
    public void setPostDate(LocalDate postDate) { this.postDate = postDate; }
    public String getMemo() { return memo; }
    public void setMemo(String memo) { this.memo = memo; }
    public SecurityEntity getCommodity() { return commodity; }
    public void setCommodity(SecurityEntity commodity) { this.commodity = commodity; }
    public String getBankId() { return bankId; }
    public void setBankId(String bankId) { this.bankId = bankId; }
    public boolean isImported() { return imported; }
    public void setImported(boolean imported) { this.imported = imported; }
    public Set<SplitEntity> getSplits() { return splits; }
    public void setSplits(Set<SplitEntity> splits) { this.splits = splits; }
    public Map<String, String> getKvp() { return kvp; }
    public void setKvp(Map<String, String> kvp) { this.kvp = kvp; }
}
