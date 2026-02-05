package com.portfolio.model.db2;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * JPA Entity representing the DB2 INVESTMENT_POSITIONS table.
 * Maps to DB2 DDL: db2-definitions.sql
 * 
 * DB2 Table: INVESTMENT_POSITIONS
 * Application Plan: PORTPLAN
 * 
 * DB2 Column Mapping:
 * - PORTFOLIO_ID: CHAR(8) NOT NULL -> portfolioId (Part of composite PK, FK to PORTFOLIO_MASTER)
 * - INVESTMENT_ID: CHAR(10) NOT NULL -> investmentId (Part of composite PK)
 * - POSITION_DATE: DATE NOT NULL -> positionDate (Part of composite PK)
 * - QUANTITY: DECIMAL(18,4) NOT NULL -> quantity
 * - COST_BASIS: DECIMAL(18,2) NOT NULL -> costBasis
 * - MARKET_VALUE: DECIMAL(18,2) NOT NULL -> marketValue
 * - CURRENCY_CODE: CHAR(3) NOT NULL -> currencyCode
 * - LAST_MAINT_DATE: TIMESTAMP NOT NULL -> lastMaintDate
 * - LAST_MAINT_USER: VARCHAR(8) NOT NULL -> lastMaintUser
 */
@Entity
@Table(name = "INVESTMENT_POSITIONS", indexes = {
    @Index(name = "IDX_POSITIONS_DATE", columnList = "POSITION_DATE, PORTFOLIO_ID")
})
@IdClass(InvestmentPositionId.class)
public class InvestmentPosition {

    @Id
    @Column(name = "PORTFOLIO_ID", length = 8, nullable = false)
    private String portfolioId;

    @Id
    @Column(name = "INVESTMENT_ID", length = 10, nullable = false)
    private String investmentId;

    @Id
    @Column(name = "POSITION_DATE", nullable = false)
    private LocalDate positionDate;

    @Column(name = "QUANTITY", precision = 18, scale = 4, nullable = false)
    private BigDecimal quantity;

    @Column(name = "COST_BASIS", precision = 18, scale = 2, nullable = false)
    private BigDecimal costBasis;

    @Column(name = "MARKET_VALUE", precision = 18, scale = 2, nullable = false)
    private BigDecimal marketValue;

    @Column(name = "CURRENCY_CODE", length = 3, nullable = false)
    private String currencyCode;

    @Column(name = "LAST_MAINT_DATE", nullable = false)
    private LocalDateTime lastMaintDate;

    @Column(name = "LAST_MAINT_USER", length = 8, nullable = false)
    private String lastMaintUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PORTFOLIO_ID", insertable = false, updatable = false)
    private PortfolioMaster portfolio;

    // Constructors
    public InvestmentPosition() {
    }

    public InvestmentPosition(String portfolioId, String investmentId, LocalDate positionDate) {
        this.portfolioId = portfolioId;
        this.investmentId = investmentId;
        this.positionDate = positionDate;
    }

    // Getters and Setters
    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public LocalDate getPositionDate() {
        return positionDate;
    }

    public void setPositionDate(LocalDate positionDate) {
        this.positionDate = positionDate;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getCostBasis() {
        return costBasis;
    }

    public void setCostBasis(BigDecimal costBasis) {
        this.costBasis = costBasis;
    }

    public BigDecimal getMarketValue() {
        return marketValue;
    }

    public void setMarketValue(BigDecimal marketValue) {
        this.marketValue = marketValue;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public LocalDateTime getLastMaintDate() {
        return lastMaintDate;
    }

    public void setLastMaintDate(LocalDateTime lastMaintDate) {
        this.lastMaintDate = lastMaintDate;
    }

    public String getLastMaintUser() {
        return lastMaintUser;
    }

    public void setLastMaintUser(String lastMaintUser) {
        this.lastMaintUser = lastMaintUser;
    }

    public PortfolioMaster getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(PortfolioMaster portfolio) {
        this.portfolio = portfolio;
    }

    /**
     * Calculates unrealized gain/loss.
     */
    public BigDecimal getUnrealizedGainLoss() {
        if (marketValue != null && costBasis != null) {
            return marketValue.subtract(costBasis);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Calculates unrealized gain/loss percentage.
     */
    public BigDecimal getUnrealizedGainLossPercent() {
        if (marketValue != null && costBasis != null && costBasis.compareTo(BigDecimal.ZERO) != 0) {
            return marketValue.subtract(costBasis)
                    .divide(costBasis, 4, BigDecimal.ROUND_HALF_UP)
                    .multiply(new BigDecimal("100"));
        }
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return "InvestmentPosition{" +
                "portfolioId='" + portfolioId + '\'' +
                ", investmentId='" + investmentId + '\'' +
                ", positionDate=" + positionDate +
                ", quantity=" + quantity +
                ", costBasis=" + costBasis +
                ", marketValue=" + marketValue +
                ", currencyCode='" + currencyCode + '\'' +
                '}';
    }
}
