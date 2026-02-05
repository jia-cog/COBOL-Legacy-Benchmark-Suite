package com.portfolio.model.db2;

import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.Id;
import javax.persistence.IdClass;
import javax.persistence.Index;
import javax.persistence.Table;

/**
 * JPA Entity representing the DB2 RTNCODES table (Return Code Logging).
 * Maps to DB2 DDL: RTNCODES.sql
 * Maps to COBOL copybook: RTNCODE.cpy
 * 
 * DB2 Table: RTNCODES
 * Application Plan: PORTPLAN
 * 
 * Used by:
 * - RTNCDE00 program (return code framework)
 * - All batch programs for return code tracking
 * 
 * Standard Return Codes (from ERRHAND.cpy):
 * - 0: Success (ERR-SUCCESS)
 * - 4: Warning (ERR-WARNING)
 * - 8: Error (ERR-ERROR)
 * - 12: Severe (ERR-SEVERE)
 * - 16: Terminal/Critical (ERR-TERMINAL)
 * 
 * COBOL Copybook Mapping (RTNCODE.cpy - RETURN-CODE-AREA):
 * - RC-PROGRAM-ID: PIC X(8) -> programId
 * - RC-CURRENT-CODE: PIC S9(4) COMP -> returnCode
 * - RC-HIGHEST-CODE: PIC S9(4) COMP -> highestCode
 * - RC-STATUS: PIC X -> statusCode (S=Success, W=Warning, E=Error, F=Severe)
 * - RC-MESSAGE: PIC X(80) -> messageText
 */
@Entity
@Table(name = "RTNCODES", indexes = {
    @Index(name = "RTNCODES_PRG_IDX", columnList = "PROGRAM_ID, TIMESTAMP"),
    @Index(name = "RTNCODES_STS_IDX", columnList = "STATUS_CODE, TIMESTAMP")
})
@IdClass(ReturnCodeId.class)
public class ReturnCode {

    @Id
    @Column(name = "TIMESTAMP", nullable = false)
    private LocalDateTime timestamp;

    @Id
    @Column(name = "PROGRAM_ID", length = 8, nullable = false)
    private String programId;

    @Column(name = "RETURN_CODE", nullable = false)
    private Integer returnCode;

    @Column(name = "HIGHEST_CODE", nullable = false)
    private Integer highestCode;

    @Column(name = "STATUS_CODE", length = 1, nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusCode statusCode;

    @Column(name = "MESSAGE_TEXT", length = 80)
    private String messageText;

    /**
     * Status codes matching COBOL 88-level conditions.
     */
    public enum StatusCode {
        S, // RC-STATUS-SUCCESS
        W, // RC-STATUS-WARNING
        E, // RC-STATUS-ERROR
        F  // RC-STATUS-SEVERE (Fatal)
    }

    /**
     * Standard return code values matching COBOL ERRHAND.cpy.
     */
    public static final int RC_SUCCESS = 0;
    public static final int RC_WARNING = 4;
    public static final int RC_ERROR = 8;
    public static final int RC_SEVERE = 12;
    public static final int RC_TERMINAL = 16;

    // Constructors
    public ReturnCode() {
    }

    public ReturnCode(LocalDateTime timestamp, String programId) {
        this.timestamp = timestamp;
        this.programId = programId;
    }

    // Getters and Setters
    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public String getProgramId() {
        return programId;
    }

    public void setProgramId(String programId) {
        this.programId = programId;
    }

    public Integer getReturnCode() {
        return returnCode;
    }

    public void setReturnCode(Integer returnCode) {
        this.returnCode = returnCode;
    }

    public Integer getHighestCode() {
        return highestCode;
    }

    public void setHighestCode(Integer highestCode) {
        this.highestCode = highestCode;
    }

    public StatusCode getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(StatusCode statusCode) {
        this.statusCode = statusCode;
    }

    public String getMessageText() {
        return messageText;
    }

    public void setMessageText(String messageText) {
        this.messageText = messageText;
    }

    /**
     * Determines the status code based on the return code value.
     */
    public static StatusCode determineStatusCode(int returnCode) {
        if (returnCode == RC_SUCCESS) {
            return StatusCode.S;
        } else if (returnCode == RC_WARNING) {
            return StatusCode.W;
        } else if (returnCode == RC_ERROR) {
            return StatusCode.E;
        } else {
            return StatusCode.F;
        }
    }

    /**
     * Checks if the return code indicates success.
     */
    public boolean isSuccess() {
        return returnCode != null && returnCode == RC_SUCCESS;
    }

    /**
     * Checks if the return code indicates a warning.
     */
    public boolean isWarning() {
        return returnCode != null && returnCode == RC_WARNING;
    }

    /**
     * Checks if the return code indicates an error or worse.
     */
    public boolean isError() {
        return returnCode != null && returnCode >= RC_ERROR;
    }

    /**
     * Checks if the return code indicates a severe/terminal error.
     */
    public boolean isSevere() {
        return returnCode != null && returnCode >= RC_SEVERE;
    }

    @Override
    public String toString() {
        return "ReturnCode{" +
                "timestamp=" + timestamp +
                ", programId='" + programId + '\'' +
                ", returnCode=" + returnCode +
                ", highestCode=" + highestCode +
                ", statusCode=" + statusCode +
                ", messageText='" + messageText + '\'' +
                '}';
    }
}
