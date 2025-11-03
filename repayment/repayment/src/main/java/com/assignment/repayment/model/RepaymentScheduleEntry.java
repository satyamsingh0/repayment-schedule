package com.assignment.repayment.model;

import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDate;

public class RepaymentScheduleEntry {
    private int sno;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate date;
    private String day;
    private long outstandingLoanAmountStartDay;
    private double dueInterest;
    private double emi;
    private long outstandingLoanAmountEndDay;

    public RepaymentScheduleEntry(int sno, LocalDate date, String day, long outstandingLoanAmountStartDay, double dueInterest, double emi, long outstandingLoanAmountEndDay) {
        this.sno = sno;
        this.date = date;
        this.day = day;
        this.outstandingLoanAmountStartDay = outstandingLoanAmountStartDay;
        this.dueInterest = dueInterest;
        this.emi = emi;
        this.outstandingLoanAmountEndDay = outstandingLoanAmountEndDay;
    }

    public int getSno() {
        return sno;
    }

    public void setSno(int sno) {
        this.sno = sno;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getDay() {
        return day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public long getOutstandingLoanAmountStartDay() {
        return outstandingLoanAmountStartDay;
    }

    public void setOutstandingLoanAmountStartDay(long outstandingLoanAmountStartDay) {
        this.outstandingLoanAmountStartDay = outstandingLoanAmountStartDay;
    }

    public double getDueInterest() {
        return dueInterest;
    }

    public void setDueInterest(double dueInterest) {
        this.dueInterest = dueInterest;
    }

    public double getEmi() {
        return emi;
    }

    public void setEmi(double emi) {
        this.emi = emi;
    }

    public long getOutstandingLoanAmountEndDay() {
        return outstandingLoanAmountEndDay;
    }

    public void setOutstandingLoanAmountEndDay(long outstandingLoanAmountEndDay) {
        this.outstandingLoanAmountEndDay = outstandingLoanAmountEndDay;
    }
}
