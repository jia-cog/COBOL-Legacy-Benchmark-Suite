package com.portfolio.model.db2;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

/**
 * JPA Entity representing the DB2 TRANSACTION_HISTORY table.
 * Maps to DB2 DDL: db2-definitions.sql
 * 
 * DB2 Table: TRANSACTION_HISTORY
 * Application Plan: PORTPLAN
 * 
 * DB2 Column Mapping:
 * - TRANSACTION_ID: CHAR(20) NOT NULL -> transactionId (Primary Key, format: YYYYMMDDHHMMSS + 6-digit sequence)
 * - PORTFOLIO_ID: CHAR(8) NOT NULL -> portfolioId (FK to PORTFOLIO_MASTER)
 * - TRANSACTION_DATE: DATE NOT NULL -> transactionDate
 * - TRANSACTION_TIME: TIME NOT NULL -> transactionTime
 * - INVESTMENT_ID: CHAR(10) NOT NULL -> investmentId
 * - TRANSACTION_TYPE: CHAR(2) NOT NULL -> transactionType (BU=Buy, SL=Sell, TR=Transfer, FE=Fee)
 * - QUANTITY: DECIMAL(18,4) NOT NULL -> quantity
 * - PRICE: DECIMAL(18,4) NOT NULL -> price
 * - AMOUNT: DECIMAL(18,2) NOT NULL -> amount
 * - CURRENCY_CODE: CHAR(3) NOT NULL -> currencyCode
 * - STATUS: CHAR(1) NOT NULL -> status (P=Processed, F=Failed, R=Reversed)
 * - PROCESS_DATE: TIMESTAMP NOT NULL -> processDate
 * - PROCESS_USER: VARCHAR(8) NOT NULL -> processUser
 */
@Entity
@Table(name = "TRANSACTION_HISTORY", indexes = {
    @Index(name = "IDX_TRANS_HIST_PORT", columnList = "PORTFOLIO_ID, TRANSACTION_DATE"),
    @Index(name = "IDX_TRANS_HIST_DATE", columnList = "TRANSACTION_DATE, PORTFOLIO_ID")
})
public class TransactionHistory {

    @Id
    @Column(name = "TRANSACTION_ID", length = 20, nullable = false)
    private String transactionId;

    @Column(name = "PORTFOLIO_ID", length = 8, nullable = false)
    private String portfolioId;

    @Column(name = "TRANSACTION_DATE", nullable = false)
    private LocalDate transactionDate;

    @Column(name = "TRANSACTION_TIME", nullable = false)
    private LocalTime transactionTime;

    @Column(name = "INVESTMENT_ID", length = 10, nullable = false)
    private String investmentId;

    @Column(name = "TRANSACTION_TYPE", length = 2, nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType transactionType;

    @Column(name = "QUANTITY", precision = 18, scale = 4, nullable = false)
    private BigDecimal quantity;

    @Column(name = "PRICE", precision = 18, scale = 4, nullable = false)
    private BigDecimal price;

    @Column(name = "AMOUNT", precision = 18, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "CURRENCY_CODE", length = 3, nullable = false)
    private String currencyCode;

    @Column(name = "STATUS", length = 1, nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionStatus status;

    @Column(name = "PROCESS_DATE", nullable = false)
    private LocalDateTime processDate;

    @Column(name = "PROCESS_USER", length = 8, nullable = false)
    private String processUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "PORTFOLIO_ID", insertable = false, updatable = false)
    private PortfolioMaster portfolio;

    /**
     * Transaction type codes matching DB2 column comments.
     * BU=Buy, SL=Sell, TR=Transfer, FE=Fee
     */
    public enum TransactionType {
        BU, // Buy
        SL, // Sell
        TR, // Transfer
        FE  // Fee
    }

    /**
     * Transaction status codes matching DB2 column comments.
     * P=Processed, F=Failed, R=Reversed
     */
    public enum TransactionStatus {
        P, // Processed
        F, // Failed
        R  // Reversed
    }

    // Constructors
    public TransactionHistory() {
    }

    public TransactionHistory(String transactionId) {
        this.transactionId = transactionId;
    }

    // Getters and Setters
    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public LocalTime getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(LocalTime transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(TransactionType transactionType) {
        this.transactionType = transactionType;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public TransactionStatus getStatus() {
        return status;
    }

    public void setStatus(TransactionStatus status) {
        this.status = status;
    }

    public LocalDateTime getProcessDate() {
        return processDate;
    }

    public void setProcessDate(LocalDateTime processDate) {
        this.processDate = processDate;
    }

    public String getProcessUser() {
        return processUser;
    }

    public void setProcessUser(String processUser) {
        this.processUser = processUser;
    }

    public PortfolioMaster getPortfolio() {
        return portfolio;
    }

    public void setPortfolio(PortfolioMaster portfolio) {
        this.portfolio = portfolio;
    }

    /**
     * Checks if the transaction is processed successfully.
     */
    public boolean isProcessed() {
        return status == TransactionStatus.P;
    }

    /**
     * Checks if the transaction failed.
     */
    public boolean isFailed() {
        return status == TransactionStatus.F;
    }

    /**
     * Checks if the transaction was reversed.
     */
    public boolean isReversed() {
        return status == TransactionStatus.R;
    }

    /**
     * Calculates the transaction amount if not already set.
     */
    public BigDecimal calculateAmount() {
        if (quantity != null && price != null) {
            return quantity.multiply(price);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Generates a transaction ID based on date/time and sequence.
     * Format: YYYYMMDDHHMMSS + 6-digit sequence
     */
    public static String generateTransactionId(LocalDateTime dateTime, int sequence) {
        return String.format("%04d%02d%02d%02d%02d%02d%06d",
                dateTime.getYear(),
                dateTime.getMonthValue(),
                dateTime.getDayOfMonth(),
                dateTime.getHour(),
                dateTime.getMinute(),
                dateTime.getSecond(),
                sequence);
    }

    @Override
    public String toString() {
        return "TransactionHistory{" +
                "transactionId='" + transactionId + '\'' +
                ", portfolioId='" + portfolioId + '\'' +
                ", transactionDate=" + transactionDate +
                ", transactionType=" + transactionType +
                ", investmentId='" + investmentId + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", amount=" + amount +
                ", status=" + status +
                '}';
    }
}
