package com.portfolio.model.vsam;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Java POJO representing the VSAM Portfolio Master Record (PORTMSTR).
 * Maps to COBOL copybook: PORTFLIO.cpy
 * 
 * VSAM File: PORTMSTR
 * Record Size: 400 bytes
 * Organization: KSDS (Key Sequenced Data Set)
 * Key Length: 12 bytes (Portfolio ID + Account Type + Branch ID)
 * 
 * COBOL Field Mapping:
 * - PORT-KEY (18 bytes total)
 *   - PORT-ID: PIC X(8) -> portfolioId
 *   - PORT-ACCOUNT-NO: PIC X(10) -> accountNumber
 * - PORT-CLIENT-INFO
 *   - PORT-CLIENT-NAME: PIC X(30) -> clientName
 *   - PORT-CLIENT-TYPE: PIC X(1) -> clientType (I=Individual, C=Corporate, T=Trust)
 * - PORT-PORTFOLIO-INFO
 *   - PORT-CREATE-DATE: PIC 9(8) -> createDate (YYYYMMDD)
 *   - PORT-LAST-MAINT: PIC 9(8) -> lastMaintenanceDate (YYYYMMDD)
 *   - PORT-STATUS: PIC X(1) -> status (A=Active, C=Closed, S=Suspended)
 * - PORT-FINANCIAL-INFO
 *   - PORT-TOTAL-VALUE: PIC S9(13)V99 COMP-3 -> totalValue
 *   - PORT-CASH-BALANCE: PIC S9(13)V99 COMP-3 -> cashBalance
 * - PORT-AUDIT-INFO
 *   - PORT-LAST-USER: PIC X(8) -> lastUser
 *   - PORT-LAST-TRANS: PIC 9(8) -> lastTransactionDate
 * - PORT-FILLER: PIC X(50) -> (reserved for future use)
 */
public class PortfolioMasterRecord {

    // Key fields (PORT-KEY)
    private String portfolioId;          // PORT-ID: PIC X(8)
    private String accountNumber;        // PORT-ACCOUNT-NO: PIC X(10)

    // Client info fields (PORT-CLIENT-INFO)
    private String clientName;           // PORT-CLIENT-NAME: PIC X(30)
    private ClientType clientType;       // PORT-CLIENT-TYPE: PIC X(1)

    // Portfolio info fields (PORT-PORTFOLIO-INFO)
    private LocalDate createDate;        // PORT-CREATE-DATE: PIC 9(8)
    private LocalDate lastMaintenanceDate;  // PORT-LAST-MAINT: PIC 9(8)
    private PortfolioStatus status;      // PORT-STATUS: PIC X(1)

    // Financial info fields (PORT-FINANCIAL-INFO)
    private BigDecimal totalValue;       // PORT-TOTAL-VALUE: PIC S9(13)V99 COMP-3
    private BigDecimal cashBalance;      // PORT-CASH-BALANCE: PIC S9(13)V99 COMP-3

    // Audit info fields (PORT-AUDIT-INFO)
    private String lastUser;             // PORT-LAST-USER: PIC X(8)
    private LocalDate lastTransactionDate;  // PORT-LAST-TRANS: PIC 9(8)

    /**
     * Client type codes matching COBOL 88-level conditions.
     */
    public enum ClientType {
        INDIVIDUAL('I'),  // PORT-INDIVIDUAL
        CORPORATE('C'),   // PORT-CORPORATE
        TRUST('T');       // PORT-TRUST

        private final char code;

        ClientType(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static ClientType fromCode(char code) {
            for (ClientType type : values()) {
                if (type.code == code) {
                    return type;
                }
            }
            throw new IllegalArgumentException("Unknown client type code: " + code);
        }
    }

    /**
     * Portfolio status codes matching COBOL 88-level conditions.
     */
    public enum PortfolioStatus {
        ACTIVE('A'),     // PORT-ACTIVE
        CLOSED('C'),     // PORT-CLOSED
        SUSPENDED('S');  // PORT-SUSPENDED

        private final char code;

        PortfolioStatus(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static PortfolioStatus fromCode(char code) {
            for (PortfolioStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown portfolio status code: " + code);
        }
    }

    // Constructors
    public PortfolioMasterRecord() {
    }

    public PortfolioMasterRecord(String portfolioId, String accountNumber) {
        this.portfolioId = portfolioId;
        this.accountNumber = accountNumber;
    }

    // Getters and Setters
    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public ClientType getClientType() {
        return clientType;
    }

    public void setClientType(ClientType clientType) {
        this.clientType = clientType;
    }

    public LocalDate getCreateDate() {
        return createDate;
    }

    public void setCreateDate(LocalDate createDate) {
        this.createDate = createDate;
    }

    public LocalDate getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public PortfolioStatus getStatus() {
        return status;
    }

    public void setStatus(PortfolioStatus status) {
        this.status = status;
    }

    public BigDecimal getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(BigDecimal totalValue) {
        this.totalValue = totalValue;
    }

    public BigDecimal getCashBalance() {
        return cashBalance;
    }

    public void setCashBalance(BigDecimal cashBalance) {
        this.cashBalance = cashBalance;
    }

    public String getLastUser() {
        return lastUser;
    }

    public void setLastUser(String lastUser) {
        this.lastUser = lastUser;
    }

    public LocalDate getLastTransactionDate() {
        return lastTransactionDate;
    }

    public void setLastTransactionDate(LocalDate lastTransactionDate) {
        this.lastTransactionDate = lastTransactionDate;
    }

    /**
     * Generates the composite key used for VSAM access.
     * Key structure: Portfolio ID (8) + Account Number (10) = 18 bytes
     */
    public String getCompositeKey() {
        StringBuilder key = new StringBuilder();
        key.append(String.format("%-8s", portfolioId != null ? portfolioId : ""));
        key.append(String.format("%-10s", accountNumber != null ? accountNumber : ""));
        return key.toString();
    }

    /**
     * Calculates invested value (total value minus cash balance).
     */
    public BigDecimal getInvestedValue() {
        if (totalValue != null && cashBalance != null) {
            return totalValue.subtract(cashBalance);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Checks if the portfolio is active.
     */
    public boolean isActive() {
        return status == PortfolioStatus.ACTIVE;
    }

    @Override
    public String toString() {
        return "PortfolioMasterRecord{" +
                "portfolioId='" + portfolioId + '\'' +
                ", accountNumber='" + accountNumber + '\'' +
                ", clientName='" + clientName + '\'' +
                ", clientType=" + clientType +
                ", status=" + status +
                ", totalValue=" + totalValue +
                ", cashBalance=" + cashBalance +
                '}';
    }
}
