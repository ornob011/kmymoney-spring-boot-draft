package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

@Entity
@Table(name = "institutions")
public class InstitutionEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "town", length = 255)
    private String town;

    @Column(name = "street", length = 255)
    private String street;

    @Column(name = "postcode", length = 64)
    private String postcode;

    @Column(name = "telephone", length = 64)
    private String telephone;

    @Column(name = "manager", length = 255)
    private String manager;

    @Column(name = "bankcode", length = 64)
    private String bankcode;

    @OneToMany(mappedBy = "institution", fetch = FetchType.LAZY)
    private Set<AccountEntity> accounts = new HashSet<>();

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "institution_kvp", joinColumns = @jakarta.persistence.JoinColumn(name = "institution_id"))
    @MapKeyColumn(name = "k", length = 128)
    @Column(name = "v", columnDefinition = "TEXT")
    private Map<String, String> kvp = new HashMap<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTown() { return town; }
    public void setTown(String town) { this.town = town; }
    public String getStreet() { return street; }
    public void setStreet(String street) { this.street = street; }
    public String getPostcode() { return postcode; }
    public void setPostcode(String postcode) { this.postcode = postcode; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getManager() { return manager; }
    public void setManager(String manager) { this.manager = manager; }
    public String getBankcode() { return bankcode; }
    public void setBankcode(String bankcode) { this.bankcode = bankcode; }
    public Set<AccountEntity> getAccounts() { return accounts; }
    public void setAccounts(Set<AccountEntity> accounts) { this.accounts = accounts; }
    public Map<String, String> getKvp() { return kvp; }
    public void setKvp(Map<String, String> kvp) { this.kvp = kvp; }
}
