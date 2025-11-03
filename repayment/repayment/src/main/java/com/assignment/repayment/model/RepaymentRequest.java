package com.assignment.repayment.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public class RepaymentRequest {
    @NotNull(message = "Loan amount is required")
    @Min(value = 1, message = "Loan amount must be greater than 0")
    private Long loanAmount;
    @NotNull(message = "Tenure is required")
    @Min(value = 1, message = "Tenure must be greater than 0")
    private Integer tenure;
    @NotNull(message = "Rate of interest is required")
    @Min(value = 0, message = "Rate of interest must be greater than 0")
    private Double rateOfInterest;
    @Enumerated(value = EnumType.STRING)
    private RepaymentType typeOfRepayment;

    public RepaymentRequest(Long loanAmount, Integer tenure, Double rateOfInterest, RepaymentType typeOfRepayment) {
        this.loanAmount = loanAmount;
        this.tenure = tenure;
        this.rateOfInterest = rateOfInterest;
        this.typeOfRepayment = typeOfRepayment;
    }

    public RepaymentRequest() {

    }

    public long getLoanAmount() {
        return loanAmount;
    }
    public int getTenure() {
        return tenure;
    }
    public double getRateOfInterest() {
        return rateOfInterest;
    }
    public RepaymentType getTypeOfRepayment() {
        return typeOfRepayment;
    }
    @Override
    public String toString() {
        return "Repayment{" +
                "loanAmount=" + loanAmount +
                ", tenure=" + tenure +
                ", rateOfInterest=" + rateOfInterest +
                ", typeOfRepayment=" + typeOfRepayment +
                '}';
    }
}
