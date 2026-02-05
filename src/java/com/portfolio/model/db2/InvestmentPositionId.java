package com.portfolio.model.db2;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Composite primary key class for InvestmentPosition entity.
 * Maps to DB2 INVESTMENT_POSITIONS table primary key:
 * PRIMARY KEY (PORTFOLIO_ID, INVESTMENT_ID, POSITION_DATE)
 */
public class InvestmentPositionId implements Serializable {

    private static final long serialVersionUID = 1L;

    private String portfolioId;
    private String investmentId;
    private LocalDate positionDate;

    public InvestmentPositionId() {
    }

    public InvestmentPositionId(String portfolioId, String investmentId, LocalDate positionDate) {
        this.portfolioId = portfolioId;
        this.investmentId = investmentId;
        this.positionDate = positionDate;
    }

    public String getPortfolioId() {
        return portfolioId;
    }

    public void setPortfolioId(String portfolioId) {
        this.portfolioId = portfolioId;
    }

    public String getInvestmentId() {
        return investmentId;
    }

    public void setInvestmentId(String investmentId) {
        this.investmentId = investmentId;
    }

    public LocalDate getPositionDate() {
        return positionDate;
    }

    public void setPositionDate(LocalDate positionDate) {
        this.positionDate = positionDate;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        InvestmentPositionId that = (InvestmentPositionId) o;
        return Objects.equals(portfolioId, that.portfolioId) &&
               Objects.equals(investmentId, that.investmentId) &&
               Objects.equals(positionDate, that.positionDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(portfolioId, investmentId, positionDate);
    }

    @Override
    public String toString() {
        return "InvestmentPositionId{" +
                "portfolioId='" + portfolioId + '\'' +
                ", investmentId='" + investmentId + '\'' +
                ", positionDate=" + positionDate +
                '}';
    }
}
