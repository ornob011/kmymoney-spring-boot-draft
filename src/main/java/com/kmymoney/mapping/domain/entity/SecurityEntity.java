package com.kmymoney.mapping.domain.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.MapKeyColumn;
import jakarta.persistence.Table;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "securities")
public class SecurityEntity extends BaseEntity {
    @Column(name = "name", nullable = false, length = 255)
    private String name;

    @Column(name = "trading_symbol", length = 128)
    private String tradingSymbol;

    @Column(name = "trading_market", length = 128)
    private String tradingMarket;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "trading_currency_id")
    private SecurityEntity tradingCurrency;

    @Column(name = "security_type", nullable = false, length = 64)
    private String securityType;

    @Column(name = "smallest_cash_fraction", nullable = false)
    private Integer smallestCashFraction;

    @Column(name = "smallest_account_fraction", nullable = false)
    private Integer smallestAccountFraction;

    @Column(name = "price_precision", nullable = false)
    private Integer pricePrecision;

    @Column(name = "rounding_method", nullable = false, length = 64)
    private String roundingMethod;

    @ElementCollection(fetch = FetchType.LAZY)
    @CollectionTable(name = "security_kvp", joinColumns = @JoinColumn(name = "security_id"))
    @MapKeyColumn(name = "k", length = 128)
    @Column(name = "v", columnDefinition = "TEXT")
    private Map<String, String> kvp = new HashMap<>();

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getTradingSymbol() { return tradingSymbol; }
    public void setTradingSymbol(String tradingSymbol) { this.tradingSymbol = tradingSymbol; }
    public String getTradingMarket() { return tradingMarket; }
    public void setTradingMarket(String tradingMarket) { this.tradingMarket = tradingMarket; }
    public SecurityEntity getTradingCurrency() { return tradingCurrency; }
    public void setTradingCurrency(SecurityEntity tradingCurrency) { this.tradingCurrency = tradingCurrency; }
    public String getSecurityType() { return securityType; }
    public void setSecurityType(String securityType) { this.securityType = securityType; }
    public Integer getSmallestCashFraction() { return smallestCashFraction; }
    public void setSmallestCashFraction(Integer smallestCashFraction) { this.smallestCashFraction = smallestCashFraction; }
    public Integer getSmallestAccountFraction() { return smallestAccountFraction; }
    public void setSmallestAccountFraction(Integer smallestAccountFraction) { this.smallestAccountFraction = smallestAccountFraction; }
    public Integer getPricePrecision() { return pricePrecision; }
    public void setPricePrecision(Integer pricePrecision) { this.pricePrecision = pricePrecision; }
    public String getRoundingMethod() { return roundingMethod; }
    public void setRoundingMethod(String roundingMethod) { this.roundingMethod = roundingMethod; }
    public Map<String, String> getKvp() { return kvp; }
    public void setKvp(Map<String, String> kvp) { this.kvp = kvp; }
}
