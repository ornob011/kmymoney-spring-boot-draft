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
@Table(name = "statement_import_securities")
public class StatementImportSecurityEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "statement_import_id", nullable = false)
    private StatementImportEntity statementImport;

    @Column(name = "name", length = 255)
    private String name;

    @Column(name = "symbol", length = 128)
    private String symbol;

    @Column(name = "security_id", length = 64)
    private String securityId;

    @Column(name = "smallest_fraction", precision = 24, scale = 10)
    private BigDecimal smallestFraction;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public StatementImportEntity getStatementImport() { return statementImport; }
    public void setStatementImport(StatementImportEntity statementImport) { this.statementImport = statementImport; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }
    public String getSecurityId() { return securityId; }
    public void setSecurityId(String securityId) { this.securityId = securityId; }
    public BigDecimal getSmallestFraction() { return smallestFraction; }
    public void setSmallestFraction(BigDecimal smallestFraction) { this.smallestFraction = smallestFraction; }
}
