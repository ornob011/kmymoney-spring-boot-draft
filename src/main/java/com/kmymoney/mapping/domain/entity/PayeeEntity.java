package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "payees")
public class PayeeEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "city", length = 255)
    private String city;

    @Column(name = "state", length = 255)
    private String state;

    @Column(name = "postcode", length = 64)
    private String postcode;

    @Column(name = "telephone", length = 64)
    private String telephone;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "notes", columnDefinition = "TEXT")
    private String notes;

    @Column(name = "id_pattern", length = 512)
    private String idPattern;

    @Column(name = "url_template", length = 512)
    private String urlTemplate;

    @Column(name = "matching_enabled", nullable = false)
    private boolean matchingEnabled;

    @Column(name = "using_match_key", nullable = false)
    private boolean usingMatchKey;

    @Column(name = "match_key_ignore_case", nullable = false)
    private boolean matchKeyIgnoreCase = true;

    @Column(name = "match_key", columnDefinition = "TEXT")
    private String matchKey;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "default_account_id")
    private AccountEntity defaultAccount;

    @Column(name = "reference", length = 512)
    private String reference;

    @OneToMany(mappedBy = "payee", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<PayeeIdentifierEntity> identifiers = new ArrayList<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getState() { return state; }
    public void setState(String state) { this.state = state; }
    public String getPostcode() { return postcode; }
    public void setPostcode(String postcode) { this.postcode = postcode; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getIdPattern() { return idPattern; }
    public void setIdPattern(String idPattern) { this.idPattern = idPattern; }
    public String getUrlTemplate() { return urlTemplate; }
    public void setUrlTemplate(String urlTemplate) { this.urlTemplate = urlTemplate; }
    public boolean isMatchingEnabled() { return matchingEnabled; }
    public void setMatchingEnabled(boolean matchingEnabled) { this.matchingEnabled = matchingEnabled; }
    public boolean isUsingMatchKey() { return usingMatchKey; }
    public void setUsingMatchKey(boolean usingMatchKey) { this.usingMatchKey = usingMatchKey; }
    public boolean isMatchKeyIgnoreCase() { return matchKeyIgnoreCase; }
    public void setMatchKeyIgnoreCase(boolean matchKeyIgnoreCase) { this.matchKeyIgnoreCase = matchKeyIgnoreCase; }
    public String getMatchKey() { return matchKey; }
    public void setMatchKey(String matchKey) { this.matchKey = matchKey; }
    public AccountEntity getDefaultAccount() { return defaultAccount; }
    public void setDefaultAccount(AccountEntity defaultAccount) { this.defaultAccount = defaultAccount; }
    public String getReference() { return reference; }
    public void setReference(String reference) { this.reference = reference; }
    public List<PayeeIdentifierEntity> getIdentifiers() { return identifiers; }
    public void setIdentifiers(List<PayeeIdentifierEntity> identifiers) { this.identifiers = identifiers; }
}
