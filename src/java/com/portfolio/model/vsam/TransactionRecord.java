package com.portfolio.model.vsam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * Java POJO representing the VSAM Transaction History Record (TRANFILE/TRANHIST).
 * Maps to COBOL copybook: TRNREC.cpy
 * 
 * VSAM File: TRANHIST
 * Record Size: 300 bytes
 * Organization: KSDS (Key Sequenced Data Set)
 * Key Length: 20 bytes (Date + Time + Portfolio ID + Sequence)
 * 
 * COBOL Field Mapping:
 * - TRN-KEY (28 bytes total)
 *   - TRN-DATE: PIC X(08) -> transactionDate (YYYYMMDD)
 *   - TRN-TIME: PIC X(06) -> transactionTime (HHMMSS)
 *   - TRN-PORTFOLIO-ID: PIC X(08) -> portfolioId
 *   - TRN-SEQUENCE-NO: PIC X(06) -> sequenceNumber
 * - TRN-DATA
 *   - TRN-INVESTMENT-ID: PIC X(10) -> investmentId
 *   - TRN-TYPE: PIC X(02) -> transactionType (BU=Buy, SL=Sell, TR=Transfer, FE=Fee)
 *   - TRN-QUANTITY: PIC S9(11)V9(4) COMP-3 -> quantity
 *   - TRN-PRICE: PIC S9(11)V9(4) COMP-3 -> price
 *   - TRN-AMOUNT: PIC S9(13)V9(2) COMP-3 -> amount
 *   - TRN-CURRENCY: PIC X(03) -> currencyCode
 *   - TRN-STATUS: PIC X(01) -> status (P=Pending, D=Done, F=Failed, R=Reversed)
 * - TRN-AUDIT
 *   - TRN-PROCESS-DATE: PIC X(26) -> processDate
 *   - TRN-PROCESS-USER: PIC X(08) -> processUser
 * - TRN-FILLER: PIC X(50) -> (reserved for future use)
 */
public class TransactionRecord {

    // Key fields (TRN-KEY)
    private LocalDate transactionDate;   // TRN-DATE: PIC X(08) YYYYMMDD
    private LocalTime transactionTime;   // TRN-TIME: PIC X(06) HHMMSS
    private String portfolioId;          // TRN-PORTFOLIO-ID: PIC X(08)
    private String sequenceNumber;       // TRN-SEQUENCE-NO: PIC X(06)

    // Data fields (TRN-DATA)
    private String investmentId;         // TRN-INVESTMENT-ID: PIC X(10)
    private TransactionType transactionType;  // TRN-TYPE: PIC X(02)
    private BigDecimal quantity;         // TRN-QUANTITY: PIC S9(11)V9(4) COMP-3
    private BigDecimal price;            // TRN-PRICE: PIC S9(11)V9(4) COMP-3
    private BigDecimal amount;           // TRN-AMOUNT: PIC S9(13)V9(2) COMP-3
    private String currencyCode;         // TRN-CURRENCY: PIC X(03)
    private TransactionStatus status;    // TRN-STATUS: PIC X(01)

    // Audit fields (TRN-AUDIT)
    private LocalDateTime processDate;   // TRN-PROCESS-DATE: PIC X(26)
    private String processUser;          // TRN-PROCESS-USER: PIC X(08)

    /**
     * Transaction type codes matching COBOL 88-level conditions.
     */
    public enum TransactionType {
        BUY("BU"),       // TRN-TYPE-BUY
        SELL("SL"),      // TRN-TYPE-SELL
        TRANSFER("TR"),  // TRN-TYPE-TRANS
        FEE("FE");       // TRN-TYPE-FEE

        private final String code;

        TransactionType(String code) {
            this.code = code;
        }

        public String getCode() {
            return code;
        }

        public static TransactionType fromCode(String code) {
            for (TransactionType type : values()) {
                if (type.code.equals(code)) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown transaction type code: " + code);
        }
    }

    /**
     * Transaction status codes matching COBOL 88-level conditions.
     */
    public enum TransactionStatus {
        PENDING('P'),    // TRN-STATUS-PEND
        DONE('D'),       // TRN-STATUS-DONE
        FAILED('F'),     // TRN-STATUS-FAIL
        REVERSED('R');   // TRN-STATUS-REV

        private final char code;

        TransactionStatus(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static TransactionStatus fromCode(char code) {
            for (TransactionStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown transaction status code: " + code);
        }
    }

    // Constructors
    public TransactionRecord() {
    }

    public TransactionRecord(LocalDate transactionDate, LocalTime transactionTime, 
                            String portfolioId, String sequenceNumber) {
        this.transactionDate = transactionDate;
        this.transactionTime = transactionTime;
        this.portfolioId = portfolioId;
        this.sequenceNumber = sequenceNumber;
    }

    // Getters and Setters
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

    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(String sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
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

    /**
     * Generates the composite key used for VSAM access.
     * Key structure: Date (8) + Time (6) + Portfolio ID (8) + Sequence (6) = 28 bytes
     */
    public String getCompositeKey() {
        StringBuilder key = new StringBuilder();
        if (transactionDate != null) {
            key.append(String.format("%04d%02d%02d",
                transactionDate.getYear(),
                transactionDate.getMonthValue(),
                transactionDate.getDayOfMonth()));
        } else {
            key.append("        ");
        }
        if (transactionTime != null) {
            key.append(String.format("%02d%02d%02d",
                transactionTime.getHour(),
                transactionTime.getMinute(),
                transactionTime.getSecond()));
        } else {
            key.append("      ");
        }
        key.append(String.format("%-8s", portfolioId != null ? portfolioId : ""));
        key.append(String.format("%-6s", sequenceNumber != null ? sequenceNumber : ""));
        return key.toString();
    }

    /**
     * Calculates the transaction amount if not already set.
     * Amount = Quantity * Price
     */
    public BigDecimal calculateAmount() {
        if (quantity != null && price != null) {
            return quantity.multiply(price);
        }
        return BigDecimal.ZERO;
    }

    @Override
    public String toString() {
        return "TransactionRecord{" +
                "transactionDate=" + transactionDate +
                ", transactionTime=" + transactionTime +
                ", portfolioId='" + portfolioId + '\'' +
                ", sequenceNumber='" + sequenceNumber + '\'' +
                ", investmentId='" + investmentId + '\'' +
                ", transactionType=" + transactionType +
                ", quantity=" + quantity +
                ", price=" + price +
                ", amount=" + amount +
                ", status=" + status +
                '}';
    }
}
