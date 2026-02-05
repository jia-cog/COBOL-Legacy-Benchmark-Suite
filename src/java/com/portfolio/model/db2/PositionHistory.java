package com.portfolio.model.db2;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * JPA Entity representing the DB2 POSHIST table (Position History).
 * Maps to DB2 DDL: POSHIST.sql
 * 
 * DB2 Table: POSHIST
 * Tablespace: POSHIST in POSMVP database
 * Partitioned by: TRANS_DATE (quarterly partitions)
 * Application Plan: PORTPLAN (defined in PORTDFN.csd lines 82-88)
 * 
 * Used by:
 * - HISTLD00 program (batch loader from VSAM to DB2)
 * - INQHIST program (online inquiry via CICS)
 * - RPTPOS00 program (position reporting)
 * 
 * SQL Example from INQHIST.cbl (lines 130-135):
 * SELECT TRANS_DATE, TRANS_TYPE, TRANS_UNITS, TRANS_PRICE, TRANS_AMOUNT 
 * FROM POSHIST WHERE ACCOUNT_NO = ? ORDER BY TRANS_DATE DESC
 * 
 * COBOL Copybook Mapping (DBTBLS.cpy - POSHIST-RECORD):
 * - PH-ACCOUNT-NO: PIC X(8) -> accountNo
 * - PH-PORTFOLIO-ID: PIC X(10) -> portfolioId
 * - PH-TRANS-DATE: PIC X(10) -> transDate
 * - PH-TRANS-TIME: PIC X(8) -> transTime
 * - PH-TRANS-TYPE: PIC X(2) -> transType
 * - PH-SECURITY-ID: PIC X(12) -> securityId
 * - PH-QUANTITY: PIC S9(12)V9(3) COMP-3 -> quantity
 * - PH-PRICE: PIC S9(12)V9(3) COMP-3 -> price
 * - PH-AMOUNT: PIC S9(13)V9(2) COMP-3 -> amount
 * - PH-FEES: PIC S9(13)V9(2) COMP-3 -> fees
 * - PH-TOTAL-AMOUNT: PIC S9(13)V9(2) COMP-3 -> totalAmount
 * - PH-COST-BASIS: PIC S9(13)V9(2) COMP-3 -> costBasis
 * - PH-GAIN-LOSS: PIC S9(13)V9(2) COMP-3 -> gainLoss
 * - PH-PROCESS-DATE: PIC X(10) -> processDate
 * - PH-PROCESS-TIME: PIC X(8) -> processTime
 * - PH-PROGRAM-ID: PIC X(8) -> programId
 * - PH-USER-ID: PIC X(8) -> userId
 * - PH-AUDIT-TIMESTAMP: PIC X(26) -> auditTimestamp
 */
@Entity
@Table(name = "POSHIST", indexes = {
    @Index(name = "POSHIST_IX1", columnList = "SECURITY_ID, TRANS_DATE"),
    @Index(name = "POSHIST_IX2", columnList = "PROCESS_DATE, PROGRAM_ID")
})
@IdClass(PositionHistoryId.class)
public class PositionHistory {

    @Id
    @Column(name = "ACCOUNT_NO", length = 8, nullable = false)
    private String accountNo;

    @Id
    @Column(name = "PORTFOLIO_ID", length = 10, nullable = false)
    private String portfolioId;

    @Id
    @Column(name = "TRANS_DATE", nullable = false)
    private LocalDate transDate;

    @Id
    @Column(name = "TRANS_TIME", nullable = false)
    private LocalTime transTime;

    @Column(name = "TRANS_TYPE", length = 2, nullable = false)
    @Enumerated(EnumType.STRING)
    private TransactionType transType;

    @Column(name = "SECURITY_ID", length = 12, nullable = false)
    private String securityId;

    @Column(name = "QUANTITY", precision = 15, scale = 3, nullable = false)
    private BigDecimal quantity;

    @Column(name = "PRICE", precision = 15, scale = 3, nullable = false)
    private BigDecimal price;

    @Column(name = "AMOUNT", precision = 15, scale = 2, nullable = false)
    private BigDecimal amount;

    @Column(name = "FEES", precision = 15, scale = 2, nullable = false)
    private BigDecimal fees = BigDecimal.ZERO;

    @Column(name = "TOTAL_AMOUNT", precision = 15, scale = 2, nullable = false)
    private BigDecimal totalAmount;

    @Column(name = "COST_BASIS", precision = 15, scale = 2, nullable = false)
    private BigDecimal costBasis;

    @Column(name = "GAIN_LOSS", precision = 15, scale = 2, nullable = false)
    private BigDecimal gainLoss;

    @Column(name = "PROCESS_DATE", nullable = false)
    private LocalDate processDate;

    @Column(name = "PROCESS_TIME", nullable = false)
    private LocalTime processTime;

    @Column(name = "PROGRAM_ID", length = 8, nullable = false)
    private String programId;

    @Column(name = "USER_ID", length = 8, nullable = false)
    private String userId;

    @Column(name = "AUDIT_TIMESTAMP", nullable = false)
    private LocalDateTime auditTimestamp;

    /**
     * Transaction type codes matching DB2 column comments.
     * BU=Buy, SL=Sell, TR=Transfer
     */
    public enum TransactionType {
        BU, // Buy
        SL, // Sell
        TR  // Transfer
    }

    // Constructors
    public PositionHistory() {
    }

    public PositionHistory(String accountNo, String portfolioId, LocalDate transDate, LocalTime transTime) {
        this.accountNo = accountNo;
        this.portfolioId = portfolioId;
        this.transDate = transDate;
        this.transTime = transTime;
    }

    // Getters and Setters
    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public LocalDate getTransDate() {
        return transDate;
    }

    public void setTransDate(LocalDate transDate) {
        this.transDate = transDate;
    }

    public LocalTime getTransTime() {
        return transTime;
    }

    public void setTransTime(LocalTime transTime) {
        this.transTime = transTime;
    }

    public TransactionType getTransType() {
        return transType;
    }

    public void setTransType(TransactionType transType) {
        this.transType = transType;
    }

    public String getSecurityId() {
        return securityId;
    }

    public void setSecurityId(String securityId) {
        this.securityId = securityId;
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

    public BigDecimal getFees() {
        return fees;
    }

    public void setFees(BigDecimal fees) {
        this.fees = fees;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public BigDecimal getCostBasis() {
        return costBasis;
    }

    public void setCostBasis(BigDecimal costBasis) {
        this.costBasis = costBasis;
    }

    public BigDecimal getGainLoss() {
        return gainLoss;
    }

    public void setGainLoss(BigDecimal gainLoss) {
        this.gainLoss = gainLoss;
    }

    public LocalDate getProcessDate() {
        return processDate;
    }

    public void setProcessDate(LocalDate processDate) {
        this.processDate = processDate;
    }

    public LocalTime getProcessTime() {
        return processTime;
    }

    public void setProcessTime(LocalTime processTime) {
        this.processTime = processTime;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getAuditTimestamp() {
        return auditTimestamp;
    }

    public void setAuditTimestamp(LocalDateTime auditTimestamp) {
        this.auditTimestamp = auditTimestamp;
    }

    /**
     * Calculates the total amount including fees.
     */
    public BigDecimal calculateTotalAmount() {
        if (amount != null && fees != null) {
            return amount.add(fees);
        }
        return amount != null ? amount : BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return "PositionHistory{" +
                "accountNo='" + accountNo + '\'' +
                ", portfolioId='" + portfolioId + '\'' +
                ", transDate=" + transDate +
                ", transTime=" + transTime +
                ", transType=" + transType +
                ", securityId='" + securityId + '\'' +
                ", quantity=" + quantity +
                ", price=" + price +
                ", amount=" + amount +
                ", gainLoss=" + gainLoss +
                '}';
    }
}
