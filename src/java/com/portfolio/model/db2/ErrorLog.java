package com.portfolio.model.db2;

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
 * JPA Entity representing the DB2 ERRLOG table (Error Logging).
 * Maps to DB2 DDL: ERRLOG.sql
 * 
 * DB2 Table: ERRLOG
 * Tablespace: ERRLOG in POSMVP database
 * Application Plan: PORTPLAN
 * 
 * Used by:
 * - ERRHNDL program (centralized error handler)
 * - RPTAUD00 program (audit reporting)
 * - UTLMON00 program (system monitoring)
 * 
 * COBOL Copybook Mapping (DBTBLS.cpy - ERRLOG-RECORD):
 * - EL-ERROR-TIMESTAMP: PIC X(26) -> errorTimestamp
 * - EL-PROGRAM-ID: PIC X(8) -> programId
 * - EL-ERROR-TYPE: PIC X(1) -> errorType (S=System, A=Application, D=Data)
 * - EL-ERROR-SEVERITY: PIC S9(4) COMP -> errorSeverity (1=Info, 2=Warning, 3=Error, 4=Severe)
 * - EL-ERROR-CODE: PIC X(8) -> errorCode
 * - EL-ERROR-MESSAGE: PIC X(200) -> errorMessage
 * - EL-PROCESS-DATE: PIC X(10) -> processDate
 * - EL-PROCESS-TIME: PIC X(8) -> processTime
 * - EL-USER-ID: PIC X(8) -> userId
 * - EL-ADDITIONAL-INFO: PIC X(500) -> additionalInfo
 */
@Entity
@Table(name = "ERRLOG", indexes = {
    @Index(name = "ERRLOG_IX1", columnList = "PROCESS_DATE, ERROR_SEVERITY DESC")
})
@IdClass(ErrorLogId.class)
public class ErrorLog {

    @Id
    @Column(name = "ERROR_TIMESTAMP", nullable = false)
    private LocalDateTime errorTimestamp;

    @Id
    @Column(name = "PROGRAM_ID", length = 8, nullable = false)
    private String programId;

    @Column(name = "ERROR_TYPE", length = 1, nullable = false)
    @Enumerated(EnumType.STRING)
    private ErrorType errorType;

    @Column(name = "ERROR_SEVERITY", nullable = false)
    private Integer errorSeverity;

    @Column(name = "ERROR_CODE", length = 8, nullable = false)
    private String errorCode;

    @Column(name = "ERROR_MESSAGE", length = 200, nullable = false)
    private String errorMessage;

    @Column(name = "PROCESS_DATE", nullable = false)
    private LocalDate processDate;

    @Column(name = "PROCESS_TIME", nullable = false)
    private LocalTime processTime;

    @Column(name = "USER_ID", length = 8, nullable = false)
    private String userId;

    @Column(name = "ADDITIONAL_INFO", length = 500)
    private String additionalInfo;

    /**
     * Error type codes matching COBOL 88-level conditions.
     * S=System, A=Application, D=Data
     */
    public enum ErrorType {
        S, // System error (EL-TYPE-SYSTEM)
        A, // Application error (EL-TYPE-APP)
        D  // Data error (EL-TYPE-DATA)
    }

    /**
     * Error severity levels matching COBOL 88-level conditions.
     */
    public enum ErrorSeverity {
        INFO(1),     // EL-SEV-INFO
        WARNING(2),  // EL-SEV-WARN
        ERROR(3),    // EL-SEV-ERROR
        SEVERE(4);   // EL-SEV-SEVERE

        private final int level;

        ErrorSeverity(int level) {
            this.level = level;
        }

        public int getLevel() {
            return level;
        }

        public static ErrorSeverity fromLevel(int level) {
            for (ErrorSeverity severity : values()) {
                if (severity.level == level) {
                    return severity;
                }
            }
            throw new IllegalArgumentException("Unknown error severity level: " + level);
        }
    }

    // Constructors
    public ErrorLog() {
    }

    public ErrorLog(LocalDateTime errorTimestamp, String programId) {
        this.errorTimestamp = errorTimestamp;
        this.programId = programId;
    }

    // Getters and Setters
    public LocalDateTime getErrorTimestamp() {
        return errorTimestamp;
    }

    public void setErrorTimestamp(LocalDateTime errorTimestamp) {
        this.errorTimestamp = errorTimestamp;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public ErrorType getErrorType() {
        return errorType;
    }

    public void setErrorType(ErrorType errorType) {
        this.errorType = errorType;
    }

    public Integer getErrorSeverity() {
        return errorSeverity;
    }

    public void setErrorSeverity(Integer errorSeverity) {
        this.errorSeverity = errorSeverity;
    }

    /**
     * Sets error severity using the ErrorSeverity enum.
     */
    public void setErrorSeverity(ErrorSeverity severity) {
        this.errorSeverity = severity.getLevel();
    }

    /**
     * Gets error severity as an ErrorSeverity enum.
     */
    public ErrorSeverity getErrorSeverityEnum() {
        return ErrorSeverity.fromLevel(errorSeverity);
    }

    public String getErrorCode() {
        return errorCode;
    }

    public void setErrorCode(String errorCode) {
        this.errorCode = errorCode;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public void setErrorMessage(String errorMessage) {
        this.errorMessage = errorMessage;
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

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getAdditionalInfo() {
        return additionalInfo;
    }

    public void setAdditionalInfo(String additionalInfo) {
        this.additionalInfo = additionalInfo;
    }

    /**
     * Checks if this is a severe error.
     */
    public boolean isSevere() {
        return errorSeverity != null && errorSeverity >= ErrorSeverity.SEVERE.getLevel();
    }

    /**
     * Checks if this is an error or higher severity.
     */
    public boolean isError() {
        return errorSeverity != null && errorSeverity >= ErrorSeverity.ERROR.getLevel();
    }

    @Override
    public String toString() {
        return "ErrorLog{" +
                "errorTimestamp=" + errorTimestamp +
                ", programId='" + programId + '\'' +
                ", errorType=" + errorType +
                ", errorSeverity=" + errorSeverity +
                ", errorCode='" + errorCode + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", userId='" + userId + '\'' +
                '}';
    }
}
