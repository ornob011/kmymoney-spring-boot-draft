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
import java.time.LocalDate;

@Entity
@Table(name = "prices")
public class PriceEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "from_security_id", nullable = false)
    private SecurityEntity fromSecurity;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "to_security_id", nullable = false)
    private SecurityEntity toSecurity;

    @Column(name = "price_date", nullable = false)
    private LocalDate priceDate;

    @Column(name = "rate", nullable = false, precision = 24, scale = 10)
    private BigDecimal rate;

    @Column(name = "source", length = 255)
    private String source;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public SecurityEntity getFromSecurity() { return fromSecurity; }
    public void setFromSecurity(SecurityEntity fromSecurity) { this.fromSecurity = fromSecurity; }
    public SecurityEntity getToSecurity() { return toSecurity; }
    public void setToSecurity(SecurityEntity toSecurity) { this.toSecurity = toSecurity; }
    public LocalDate getPriceDate() { return priceDate; }
    public void setPriceDate(LocalDate priceDate) { this.priceDate = priceDate; }
    public BigDecimal getRate() { return rate; }
    public void setRate(BigDecimal rate) { this.rate = rate; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
}
