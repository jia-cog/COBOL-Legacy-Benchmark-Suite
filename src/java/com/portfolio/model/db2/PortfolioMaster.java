package com.portfolio.model.db2;

import java.time.LocalDate;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * JPA Entity representing the DB2 PORTFOLIO_MASTER table.
 * Maps to DB2 DDL: db2-definitions.sql
 * 
 * DB2 Table: PORTFOLIO_MASTER
 * Application Plan: PORTPLAN
 * 
 * DB2 Column Mapping:
 * - PORTFOLIO_ID: CHAR(8) NOT NULL -> portfolioId (Primary Key)
 * - ACCOUNT_TYPE: CHAR(2) NOT NULL -> accountType
 * - BRANCH_ID: CHAR(2) NOT NULL -> branchId
 * - CLIENT_ID: CHAR(10) NOT NULL -> clientId
 * - PORTFOLIO_NAME: VARCHAR(50) NOT NULL -> portfolioName
 * - CURRENCY_CODE: CHAR(3) NOT NULL -> currencyCode
 * - RISK_LEVEL: CHAR(1) NOT NULL -> riskLevel
 * - STATUS: CHAR(1) NOT NULL -> status (A=Active, C=Closed, S=Suspended)
 * - OPEN_DATE: DATE NOT NULL -> openDate
 * - CLOSE_DATE: DATE -> closeDate
 * - LAST_MAINT_DATE: TIMESTAMP NOT NULL -> lastMaintDate
 * - LAST_MAINT_USER: VARCHAR(8) NOT NULL -> lastMaintUser
 */
@Entity
@Table(name = "PORTFOLIO_MASTER", indexes = {
    @Index(name = "IDX_PORT_MASTER_CLIENT", columnList = "CLIENT_ID, STATUS")
})
public class PortfolioMaster {

    @Id
    @Column(name = "PORTFOLIO_ID", length = 8, nullable = false)
    private String portfolioId;

    @Column(name = "ACCOUNT_TYPE", length = 2, nullable = false)
    private String accountType;

    @Column(name = "BRANCH_ID", length = 2, nullable = false)
    private String branchId;

    @Column(name = "CLIENT_ID", length = 10, nullable = false)
    private String clientId;

    @Column(name = "PORTFOLIO_NAME", length = 50, nullable = false)
    private String portfolioName;

    @Column(name = "CURRENCY_CODE", length = 3, nullable = false)
    private String currencyCode;

    @Column(name = "RISK_LEVEL", length = 1, nullable = false)
    private String riskLevel;

    @Column(name = "STATUS", length = 1, nullable = false)
    @Enumerated(EnumType.STRING)
    private PortfolioStatus status;

    @Column(name = "OPEN_DATE", nullable = false)
    private LocalDate openDate;

    @Column(name = "CLOSE_DATE")
    private LocalDate closeDate;

    @Column(name = "LAST_MAINT_DATE", nullable = false)
    private LocalDateTime lastMaintDate;

    @Column(name = "LAST_MAINT_USER", length = 8, nullable = false)
    private String lastMaintUser;

    /**
     * Portfolio status codes matching DB2 column comments.
     * A=Active, C=Closed, S=Suspended
     */
    public enum PortfolioStatus {
        A, // Active
        C, // Closed
        S  // Suspended
    }

    // Constructors
    public PortfolioMaster() {
    }

    public PortfolioMaster(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    // Getters and Setters
    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }

    public String getBranchId() {
        return branchId;
    }

    public void setBranchId(String branchId) {
        this.branchId = branchId;
    }

    public String getClientId() {
        return clientId;
    }

    public void setClientId(String clientId) {
        this.clientId = clientId;
    }

    public String getPortfolioName() {
        return portfolioName;
    }

    public void setPortfolioName(String portfolioName) {
        this.portfolioName = portfolioName;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public String getRiskLevel() {
        return riskLevel;
    }

    public void setRiskLevel(String riskLevel) {
        this.riskLevel = riskLevel;
    }

    public PortfolioStatus getStatus() {
        return status;
    }

    public void setStatus(PortfolioStatus status) {
        this.status = status;
    }

    public LocalDate getOpenDate() {
        return openDate;
    }

    public void setOpenDate(LocalDate openDate) {
        this.openDate = openDate;
    }

    public LocalDate getCloseDate() {
        return closeDate;
    }

    public void setCloseDate(LocalDate closeDate) {
        this.closeDate = closeDate;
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

    /**
     * Checks if the portfolio is active.
     */
    public boolean isActive() {
        return status == PortfolioStatus.A && 
               (closeDate == null || closeDate.isAfter(LocalDate.now()));
    }

    /**
     * Checks if the portfolio is closed.
     */
    public boolean isClosed() {
        return status == PortfolioStatus.C;
    }

    /**
     * Checks if the portfolio is suspended.
     */
    public boolean isSuspended() {
        return status == PortfolioStatus.S;
    }

    @Override
    public String toString() {
        return "PortfolioMaster{" +
                "portfolioId='" + portfolioId + '\'' +
                ", clientId='" + clientId + '\'' +
                ", portfolioName='" + portfolioName + '\'' +
                ", status=" + status +
                ", openDate=" + openDate +
                ", closeDate=" + closeDate +
                '}';
    }
}
