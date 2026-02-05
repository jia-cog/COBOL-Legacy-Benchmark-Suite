package com.portfolio.model.db2;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * JPA Entity representing the DB2 AUDITLOG table (Security Audit Trail).
 * Maps to COBOL copybook: AUDITLOG.cpy
 * 
 * DB2 Table: AUDITLOG
 * Application Plan: PORTPLAN
 * 
 * Used by:
 * - SECMGR program (security manager - SEC-AUDIT requests)
 * - ERRHNDL program (error handler)
 * - RPTAUD00 program (audit reporting)
 * 
 * COBOL Copybook Mapping (AUDITLOG.cpy - AUDIT-RECORD):
 * - AUD-HEADER
 *   - AUD-TIMESTAMP: PIC X(26) -> auditTimestamp
 *   - AUD-SYSTEM-ID: PIC X(8) -> systemId
 *   - AUD-USER-ID: PIC X(8) -> userId
 *   - AUD-PROGRAM: PIC X(8) -> programId
 *   - AUD-TERMINAL: PIC X(8) -> terminalId
 * - AUD-TYPE: PIC X(4) -> auditType (TRAN=Transaction, USER=User Action, SYST=System Event)
 * - AUD-ACTION: PIC X(8) -> action (CREATE, UPDATE, DELETE, INQUIRE, LOGIN, LOGOUT, STARTUP, SHUTDOWN)
 * - AUD-STATUS: PIC X(4) -> status (SUCC=Success, FAIL=Failure, WARN=Warning)
 * - AUD-KEY-INFO
 *   - AUD-PORTFOLIO-ID: PIC X(8) -> portfolioId
 *   - AUD-ACCOUNT-NO: PIC X(10) -> accountNo
 * - AUD-BEFORE-IMAGE: PIC X(100) -> beforeImage
 * - AUD-AFTER-IMAGE: PIC X(100) -> afterImage
 * - AUD-MESSAGE: PIC X(100) -> message
 */
@Entity
@Table(name = "AUDITLOG", indexes = {
    @Index(name = "AUDITLOG_IX1", columnList = "AUDIT_TIMESTAMP, USER_ID"),
    @Index(name = "AUDITLOG_IX2", columnList = "PORTFOLIO_ID, AUDIT_TIMESTAMP")
})
public class AuditLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "AUDIT_ID")
    private Long auditId;

    @Column(name = "AUDIT_TIMESTAMP", nullable = false)
    private LocalDateTime auditTimestamp;

    @Column(name = "SYSTEM_ID", length = 8, nullable = false)
    private String systemId;

    @Column(name = "USER_ID", length = 8, nullable = false)
    private String userId;

    @Column(name = "PROGRAM_ID", length = 8, nullable = false)
    private String programId;

    @Column(name = "TERMINAL_ID", length = 8)
    private String terminalId;

    @Column(name = "AUDIT_TYPE", length = 4, nullable = false)
    @Enumerated(EnumType.STRING)
    private AuditType auditType;

    @Column(name = "ACTION", length = 8, nullable = false)
    @Enumerated(EnumType.STRING)
    private AuditAction action;

    @Column(name = "STATUS", length = 4, nullable = false)
    @Enumerated(EnumType.STRING)
    private AuditStatus status;

    @Column(name = "PORTFOLIO_ID", length = 8)
    private String portfolioId;

    @Column(name = "ACCOUNT_NO", length = 10)
    private String accountNo;

    @Column(name = "BEFORE_IMAGE", length = 100)
    private String beforeImage;

    @Column(name = "AFTER_IMAGE", length = 100)
    private String afterImage;

    @Column(name = "MESSAGE", length = 100)
    private String message;

    /**
     * Audit type codes matching COBOL 88-level conditions.
     */
    public enum AuditType {
        TRAN, // AUD-TRANSACTION - Transaction audit
        USER, // AUD-USER-ACTION - User action audit
        SYST  // AUD-SYSTEM-EVENT - System event audit
    }

    /**
     * Audit action codes matching COBOL 88-level conditions.
     */
    public enum AuditAction {
        CREATE,   // AUD-CREATE
        UPDATE,   // AUD-UPDATE
        DELETE,   // AUD-DELETE
        INQUIRE,  // AUD-INQUIRE
        LOGIN,    // AUD-LOGIN
        LOGOUT,   // AUD-LOGOUT
        STARTUP,  // AUD-STARTUP
        SHUTDOWN  // AUD-SHUTDOWN
    }

    /**
     * Audit status codes matching COBOL 88-level conditions.
     */
    public enum AuditStatus {
        SUCC, // AUD-SUCCESS
        FAIL, // AUD-FAILURE
        WARN  // AUD-WARNING
    }

    // Constructors
    public AuditLog() {
    }

    public AuditLog(LocalDateTime auditTimestamp, String userId, String programId) {
        this.auditTimestamp = auditTimestamp;
        this.userId = userId;
        this.programId = programId;
    }

    // Getters and Setters
    public Long getAuditId() {
        return auditId;
    }

    public void setAuditId(Long auditId) {
        this.auditId = auditId;
    }

    public LocalDateTime getAuditTimestamp() {
        return auditTimestamp;
    }

    public void setAuditTimestamp(LocalDateTime auditTimestamp) {
        this.auditTimestamp = auditTimestamp;
    }

    public String getSystemId() {
        return systemId;
    }

    public void setSystemId(String systemId) {
        this.systemId = systemId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public String getTerminalId() {
        return terminalId;
    }

    public void setTerminalId(String terminalId) {
        this.terminalId = terminalId;
    }

    public AuditType getAuditType() {
        return auditType;
    }

    public void setAuditType(AuditType auditType) {
        this.auditType = auditType;
    }

    public AuditAction getAction() {
        return action;
    }

    public void setAction(AuditAction action) {
        this.action = action;
    }

    public AuditStatus getStatus() {
        return status;
    }

    public void setStatus(AuditStatus status) {
        this.status = status;
    }

    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getAccountNo() {
        return accountNo;
    }

    public void setAccountNo(String accountNo) {
        this.accountNo = accountNo;
    }

    public String getBeforeImage() {
        return beforeImage;
    }

    public void setBeforeImage(String beforeImage) {
        this.beforeImage = beforeImage;
    }

    public String getAfterImage() {
        return afterImage;
    }

    public void setAfterImage(String afterImage) {
        this.afterImage = afterImage;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    /**
     * Checks if the audit entry represents a successful operation.
     */
    public boolean isSuccess() {
        return status == AuditStatus.SUCC;
    }

    /**
     * Checks if the audit entry represents a failed operation.
     */
    public boolean isFailure() {
        return status == AuditStatus.FAIL;
    }

    /**
     * Checks if this is a security-related audit entry (login/logout).
     */
    public boolean isSecurityEvent() {
        return action == AuditAction.LOGIN || action == AuditAction.LOGOUT;
    }

    @Override
    public String toString() {
        return "AuditLog{" +
                "auditId=" + auditId +
                ", auditTimestamp=" + auditTimestamp +
                ", userId='" + userId + '\'' +
                ", programId='" + programId + '\'' +
                ", auditType=" + auditType +
                ", action=" + action +
                ", status=" + status +
                ", portfolioId='" + portfolioId + '\'' +
                '}';
    }
}
