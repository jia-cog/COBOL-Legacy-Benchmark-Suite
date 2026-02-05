package com.portfolio.model.db2;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * Composite primary key class for ReturnCode entity.
 * Maps to DB2 RTNCODES table primary key:
 * PRIMARY KEY (TIMESTAMP, PROGRAM_ID)
 */
public class ReturnCodeId implements Serializable {

    private static final long serialVersionUID = 1L;

    private LocalDateTime timestamp;
    private String programId;

    public ReturnCodeId() {
    }

    public ReturnCodeId(LocalDateTime timestamp, String programId) {
        this.timestamp = timestamp;
        this.programId = programId;
    }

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

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ReturnCodeId that = (ReturnCodeId) o;
        return Objects.equals(timestamp, that.timestamp) &&
               Objects.equals(programId, that.programId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(timestamp, programId);
    }

    @Override
    public String toString() {
        return "ReturnCodeId{" +
                "timestamp=" + timestamp +
                ", programId='" + programId + '\'' +
                '}';
    }
}
