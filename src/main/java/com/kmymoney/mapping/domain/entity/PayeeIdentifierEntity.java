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

@Entity
@Table(name = "payee_identifiers")
public class PayeeIdentifierEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "payee_id", nullable = false)
    private PayeeEntity payee;

    @Column(name = "local_identifier_id")
    private Long localIdentifierId;

    @Column(name = "type_iid", nullable = false, length = 255)
    private String typeIid;

    @Column(name = "payload_json", nullable = false, columnDefinition = "jsonb")
    private String payloadJson;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public PayeeEntity getPayee() { return payee; }
    public void setPayee(PayeeEntity payee) { this.payee = payee; }
    public Long getLocalIdentifierId() { return localIdentifierId; }
    public void setLocalIdentifierId(Long localIdentifierId) { this.localIdentifierId = localIdentifierId; }
    public String getTypeIid() { return typeIid; }
    public void setTypeIid(String typeIid) { this.typeIid = typeIid; }
    public String getPayloadJson() { return payloadJson; }
    public void setPayloadJson(String payloadJson) { this.payloadJson = payloadJson; }
}
