package com.portfolio.model.vsam;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * Java POJO representing the VSAM Position Record (POSFILE).
 * Maps to COBOL copybook: POSREC.cpy
 * 
 * VSAM File: PORTFOLIO.POSITION.VSAM
 * Record Size: 200 bytes
 * Organization: KSDS (Key Sequenced Data Set)
 * Key: Account Number (accessed via CICS FILE('POSFILE'))
 * 
 * COBOL Field Mapping:
 * - POS-KEY (26 bytes total)
 *   - POS-PORTFOLIO-ID: PIC X(08) -> portfolioId
 *   - POS-DATE: PIC X(08) -> positionDate (YYYYMMDD)
 *   - POS-INVESTMENT-ID: PIC X(10) -> investmentId
 * - POS-DATA
 *   - POS-QUANTITY: PIC S9(11)V9(4) COMP-3 -> quantity
 *   - POS-COST-BASIS: PIC S9(13)V9(2) COMP-3 -> costBasis
 *   - POS-MARKET-VALUE: PIC S9(13)V9(2) COMP-3 -> marketValue
 *   - POS-CURRENCY: PIC X(03) -> currencyCode
 *   - POS-STATUS: PIC X(01) -> status (A=Active, C=Closed, P=Pending)
 * - POS-AUDIT
 *   - POS-LAST-MAINT-DATE: PIC X(26) -> lastMaintenanceDate
 *   - POS-LAST-MAINT-USER: PIC X(08) -> lastMaintenanceUser
 * - POS-FILLER: PIC X(50) -> (reserved for future use)
 */
public class PositionRecord {

    // Key fields (POS-KEY)
    private String portfolioId;          // POS-PORTFOLIO-ID: PIC X(08)
    private LocalDate positionDate;      // POS-DATE: PIC X(08) YYYYMMDD
    private String investmentId;         // POS-INVESTMENT-ID: PIC X(10)

    // Data fields (POS-DATA)
    private BigDecimal quantity;         // POS-QUANTITY: PIC S9(11)V9(4) COMP-3
    private BigDecimal costBasis;        // POS-COST-BASIS: PIC S9(13)V9(2) COMP-3
    private BigDecimal marketValue;      // POS-MARKET-VALUE: PIC S9(13)V9(2) COMP-3
    private String currencyCode;         // POS-CURRENCY: PIC X(03)
    private PositionStatus status;       // POS-STATUS: PIC X(01)

    // Audit fields (POS-AUDIT)
    private LocalDateTime lastMaintenanceDate;  // POS-LAST-MAINT-DATE: PIC X(26)
    private String lastMaintenanceUser;         // POS-LAST-MAINT-USER: PIC X(08)

    /**
     * Position status codes matching COBOL 88-level conditions.
     */
    public enum PositionStatus {
        ACTIVE('A'),    // POS-STATUS-ACTIVE
        CLOSED('C'),    // POS-STATUS-CLOSED
        PENDING('P');   // POS-STATUS-PEND

        private final char code;

        PositionStatus(char code) {
            this.code = code;
        }

        public char getCode() {
            return code;
        }

        public static PositionStatus fromCode(char code) {
            for (PositionStatus status : values()) {
                if (status.code == code) {
                    return status;
                }
            }
            throw new IllegalArgumentException("Unknown position status code: " + code);
        }
    }

    // Constructors
    public PositionRecord() {
    }

    public PositionRecord(String portfolioId, LocalDate positionDate, String investmentId) {
        this.portfolioId = portfolioId;
        this.positionDate = positionDate;
        this.investmentId = investmentId;
    }

    // Getters and Setters
    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public LocalDate getPositionDate() {
        return positionDate;
    }

    public void setPositionDate(LocalDate positionDate) {
        this.positionDate = positionDate;
    }

    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public BigDecimal getQuantity() {
        return quantity;
    }

    public void setQuantity(BigDecimal quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getCostBasis() {
        return costBasis;
    }

    public void setCostBasis(BigDecimal costBasis) {
        this.costBasis = costBasis;
    }

    public BigDecimal getMarketValue() {
        return marketValue;
    }

    public void setMarketValue(BigDecimal marketValue) {
        this.marketValue = marketValue;
    }

    public String getCurrencyCode() {
        return currencyCode;
    }

    public void setCurrencyCode(String currencyCode) {
        this.currencyCode = currencyCode;
    }

    public PositionStatus getStatus() {
        return status;
    }

    public void setStatus(PositionStatus status) {
        this.status = status;
    }

    public LocalDateTime getLastMaintenanceDate() {
        return lastMaintenanceDate;
    }

    public void setLastMaintenanceDate(LocalDateTime lastMaintenanceDate) {
        this.lastMaintenanceDate = lastMaintenanceDate;
    }

    public String getLastMaintenanceUser() {
        return lastMaintenanceUser;
    }

    public void setLastMaintenanceUser(String lastMaintenanceUser) {
        this.lastMaintenanceUser = lastMaintenanceUser;
    }

    /**
     * Calculates unrealized gain/loss based on market value and cost basis.
     */
    public BigDecimal getUnrealizedGainLoss() {
        if (marketValue != null && costBasis != null) {
            return marketValue.subtract(costBasis);
        }
        return BigDecimal.ZERO;
    }

    /**
     * Generates the composite key used for VSAM access.
     * Key structure: Portfolio ID (8) + Date (8) + Investment ID (10) = 26 bytes
     */
    public String getCompositeKey() {
        StringBuilder key = new StringBuilder();
        key.append(String.format("%-8s", portfolioId != null ? portfolioId : ""));
        if (positionDate != null) {
            key.append(String.format("%04d%02d%02d", 
                positionDate.getYear(), 
                positionDate.getMonthValue(), 
                positionDate.getDayOfMonth()));
        } else {
            key.append("        ");
        }
        key.append(String.format("%-10s", investmentId != null ? investmentId : ""));
        return key.toString();
    }

    @Override
    public String toString() {
        return "PositionRecord{" +
                "portfolioId='" + portfolioId + '\'' +
                ", positionDate=" + positionDate +
                ", investmentId='" + investmentId + '\'' +
                ", quantity=" + quantity +
                ", costBasis=" + costBasis +
                ", marketValue=" + marketValue +
                ", currencyCode='" + currencyCode + '\'' +
                ", status=" + status +
                '}';
    }
}
