package com.portfolio.model.vsam;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Java POJO representing the VSAM History Record (POSHIST VSAM file).
 * Maps to COBOL copybook: HISTREC.cpy
 * 
 * VSAM File: POSHIST
 * Record Size: 350 bytes
 * Organization: KSDS (Key Sequenced Data Set)
 * Key Length: 18 bytes (Portfolio ID + Date + Investment ID)
 * 
 * Note: This is the VSAM-based history record for audit trail purposes.
 * For analytical queries, the DB2 POSHIST table is used instead.
 * 
 * COBOL Field Mapping:
 * - HIST-KEY (26 bytes total)
 *   - HIST-PORTFOLIO-ID: PIC X(08) -> portfolioId
 *   - HIST-DATE: PIC X(08) -> historyDate (YYYYMMDD)
 *   - HIST-TIME: PIC X(06) -> historyTime (HHMMSS)
 *   - HIST-SEQ-NO: PIC X(04) -> sequenceNumber
 * - HIST-DATA
 *   - HIST-RECORD-TYPE: PIC X(02) -> recordType (PT=Portfolio, PS=Position, TR=Transaction)
 *   - HIST-ACTION-CODE: PIC X(01) -> actionCode (A=Add, C=Change, D=Delete)
 *   - HIST-BEFORE-IMAGE: PIC X(400) -> beforeImage
 *   - HIST-AFTER-IMAGE: PIC X(400) -> afterImage
 *   - HIST-REASON-CODE: PIC X(04) -> reasonCode
 * - HIST-AUDIT
 *   - HIST-PROCESS-DATE: PIC X(26) -> processDate
 *   - HIST-PROCESS-USER: PIC X(08) -> processUser
 * - HIST-FILLER: PIC X(50) -> (reserved for future use)
 */
public class HistoryRecord {

    // Key fields (HIST-KEY)
    private String portfolioId;          // HIST-PORTFOLIO-ID: PIC X(08)
    private LocalDate historyDate;       // HIST-DATE: PIC X(08) YYYYMMDD
    private LocalTime historyTime;       // HIST-TIME: PIC X(06) HHMMSS
    private String sequenceNumber;       // HIST-SEQ-NO: PIC X(04)

    // Data fields (HIST-DATA)
    private RecordType recordType;       // HIST-RECORD-TYPE: PIC X(02)
    private ActionCode actionCode;       // HIST-ACTION-CODE: PIC X(01)
    private String beforeImage;          // HIST-BEFORE-IMAGE: PIC X(400)
    private String afterImage;           // HIST-AFTER-IMAGE: PIC X(400)
    private String reasonCode;           // HIST-REASON-CODE: PIC X(04)

    // Audit fields (HIST-AUDIT)
    private LocalDateTime processDate;   // HIST-PROCESS-DATE: PIC X(26)
    private String processUser;          // HIST-PROCESS-USER: PIC X(08)

    /**
     * Record type codes matching COBOL 88-level conditions.
     */
    public enum RecordType {
        PORTFOLIO("PT"),   // HIST-TYPE-PORT
        POSITION("PS"),    // HIST-TYPE-POS
        TRANSACTION("TR"); // HIST-TYPE-TRN

        private final String code;

        RecordType(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }

        public static RecordType fromCode(String code) {
            for (RecordType type : values()) {
                if (type.code.equals(code)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown record type code: " + code);
        }
    }

    /**
     * Action code matching COBOL 88-level conditions.
     */
    public enum ActionCode {
        ADD('A'),      // HIST-ACTION-ADD
        CHANGE('C'),   // HIST-ACTION-CHG
        DELETE('D');   // HIST-ACTION-DEL

        private final char code;

        ActionCode(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static ActionCode fromCode(char code) {
            for (ActionCode action : values()) {
                if (action.code == code) {
                    return action;
                }
            }
            throw new IllegalArgumentException("Unknown action code: " + code);
        }
    }

    // Constructors
    public HistoryRecord() {
    }

    public HistoryRecord(String portfolioId, LocalDate historyDate, LocalTime historyTime, String sequenceNumber) {
        this.portfolioId = portfolioId;
        this.historyDate = historyDate;
        this.historyTime = historyTime;
        this.sequenceNumber = sequenceNumber;
    }

    // Getters and Setters
    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public LocalDate getHistoryDate() {
        return historyDate;
    }

    public void setHistoryDate(LocalDate historyDate) {
        this.historyDate = historyDate;
    }

    public LocalTime getHistoryTime() {
        return historyTime;
    }

    public void setHistoryTime(LocalTime historyTime) {
        this.historyTime = historyTime;
    }

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public RecordType getRecordType() {
        return recordType;
    }

    public void setRecordType(RecordType recordType) {
        this.recordType = recordType;
    }

    public ActionCode getActionCode() {
        return actionCode;
    }

    public void setActionCode(ActionCode actionCode) {
        this.actionCode = actionCode;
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

    public String getReasonCode() {
        return reasonCode;
    }

    public void setReasonCode(String reasonCode) {
        this.reasonCode = reasonCode;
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

    /**
     * Generates the composite key used for VSAM access.
     * Key structure: Portfolio ID (8) + Date (8) + Time (6) + Sequence (4) = 26 bytes
     */
    public String getCompositeKey() {
        StringBuilder key = new StringBuilder();
        key.append(String.format("%-8s", portfolioId != null ? portfolioId : ""));
        if (historyDate != null) {
            key.append(String.format("%04d%02d%02d",
                historyDate.getYear(),
                historyDate.getMonthValue(),
                historyDate.getDayOfMonth()));
        } else {
            key.append("        ");
        }
        if (historyTime != null) {
            key.append(String.format("%02d%02d%02d",
                historyTime.getHour(),
                historyTime.getMinute(),
                historyTime.getSecond()));
        } else {
            key.append("      ");
        }
        key.append(String.format("%-4s", sequenceNumber != null ? sequenceNumber : ""));
        return key.toString();
    }

    /**
     * Checks if this is an add operation.
     */
    public boolean isAddAction() {
        return actionCode == ActionCode.ADD;
    }

    /**
     * Checks if this is a change operation.
     */
    public boolean isChangeAction() {
        return actionCode == ActionCode.CHANGE;
    }

    /**
     * Checks if this is a delete operation.
     */
    public boolean isDeleteAction() {
        return actionCode == ActionCode.DELETE;
    }

    @Override
    public String toString() {
        return "HistoryRecord{" +
                "portfolioId='" + portfolioId + '\'' +
                ", historyDate=" + historyDate +
                ", historyTime=" + historyTime +
                ", sequenceNumber='" + sequenceNumber + '\'' +
                ", recordType=" + recordType +
                ", actionCode=" + actionCode +
                ", reasonCode='" + reasonCode + '\'' +
                ", processUser='" + processUser + '\'' +
                '}';
    }
}
