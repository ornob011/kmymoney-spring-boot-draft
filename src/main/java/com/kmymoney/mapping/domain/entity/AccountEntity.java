package com.kmymoney.mapping.domain.entity;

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
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Entity
@Table(name = "accounts")
public class AccountEntity extends BaseEntity {
    @Column(name = "account_type", nullable = false, length = 64)
    private String accountType;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "institution_id")
    private InstitutionEntity institution;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "parent_account_id")
    private AccountEntity parent;

    @OneToMany(mappedBy = "parent", fetch = FetchType.LAZY)
    private Set<AccountEntity> children = new HashSet<>();

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "currency_id")
    private SecurityEntity currency;

    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "number", length = 128)
    private String number;

    @Column(name = "description", columnDefinition = "TEXT")
    private String description;

    @Column(name = "last_modified")
    private LocalDate lastModified;

    @Column(name = "opening_date")
    private LocalDate openingDate;

    @Column(name = "last_reconciliation_date")
    private LocalDate lastReconciliationDate;

    @Column(name = "balance", precision = 24, scale = 10)
    private BigDecimal balance;

    @Column(name = "total_posted_value", precision = 24, scale = 10)
    private BigDecimal totalPostedValue;

    @Column(name = "posted_value", precision = 24, scale = 10)
    private BigDecimal postedValue;

    @Column(name = "fraction")
    private Integer fraction;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "account_kvp", joinColumns = @JoinColumn(name = "account_id"))
    @MapKeyColumn(name = "k", length = 128)
    @Column(name = "v", columnDefinition = "TEXT")
    private Map<String, String> kvp = new HashMap<>();

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    public InstitutionEntity getInstitution() { return institution; }
    public void setInstitution(InstitutionEntity institution) { this.institution = institution; }
    public AccountEntity getParent() { return parent; }
    public void setParent(AccountEntity parent) { this.parent = parent; }
    public Set<AccountEntity> getChildren() { return children; }
    public void setChildren(Set<AccountEntity> children) { this.children = children; }
    public SecurityEntity getCurrency() { return currency; }
    public void setCurrency(SecurityEntity currency) { this.currency = currency; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNumber() { return number; }
    public void setNumber(String number) { this.number = number; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDate getLastModified() { return lastModified; }
    public void setLastModified(LocalDate lastModified) { this.lastModified = lastModified; }
    public LocalDate getOpeningDate() { return openingDate; }
    public void setOpeningDate(LocalDate openingDate) { this.openingDate = openingDate; }
    public LocalDate getLastReconciliationDate() { return lastReconciliationDate; }
    public void setLastReconciliationDate(LocalDate lastReconciliationDate) { this.lastReconciliationDate = lastReconciliationDate; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public BigDecimal getTotalPostedValue() { return totalPostedValue; }
    public void setTotalPostedValue(BigDecimal totalPostedValue) { this.totalPostedValue = totalPostedValue; }
    public BigDecimal getPostedValue() { return postedValue; }
    public void setPostedValue(BigDecimal postedValue) { this.postedValue = postedValue; }
    public Integer getFraction() { return fraction; }
    public void setFraction(Integer fraction) { this.fraction = fraction; }
    public Map<String, String> getKvp() { return kvp; }
    public void setKvp(Map<String, String> kvp) { this.kvp = kvp; }
}
