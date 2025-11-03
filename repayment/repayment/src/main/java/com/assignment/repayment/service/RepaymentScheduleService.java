package com.assignment.repayment.service;
import com.assignment.repayment.exception.InvalidRepaymentType;
import com.assignment.repayment.model.RepaymentRequest;
import com.assignment.repayment.model.RepaymentType;
import com.assignment.repayment.model.RepaymentScheduleEntry;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class RepaymentScheduleService {
    public List<RepaymentScheduleEntry> generateRepaymentSchedule(RepaymentRequest repaymentRequest) {
        double dueInterest;
        int noOfEntries;
        double simpleInterest = calculateSimpleInterest(repaymentRequest);
        switch (repaymentRequest.getTypeOfRepayment()){
            case MONTHLY -> {
                noOfEntries = repaymentRequest.getTenure();
                dueInterest = simpleInterest/12; //monthly
            }
            case WEEKLY -> {
                noOfEntries = 52 * repaymentRequest.getTenure()/12;
                dueInterest = simpleInterest/52; //weekly
            }
            default -> throw new InvalidRepaymentType("Invalid repayment type");
        }
        return buildRepaymentEntries(repaymentRequest, repaymentRequest.getLoanAmount(),noOfEntries, simpleInterest, dueInterest);
    }
    public List<RepaymentScheduleEntry> buildRepaymentEntries(RepaymentRequest repaymentRequest, long loanAmount, int noOfEntries, double simpleInterest, double dueInterest){
        List<RepaymentScheduleEntry> entries = new ArrayList<>();
        double emi = (repaymentRequest.getLoanAmount() + simpleInterest)/noOfEntries;
        long balanceAfterRepayment = (long) ((repaymentRequest.getLoanAmount()+simpleInterest) - emi);
        LocalDate paymentDate = LocalDate.now();
        for(int i=1;i<=noOfEntries;i++){
            if(i==noOfEntries){
                emi += balanceAfterRepayment;
                balanceAfterRepayment = 0;
            }
            entries.add(new RepaymentScheduleEntry(i,
                    paymentDate,
                    paymentDate.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH),
                    loanAmount,round(dueInterest),
                    round(emi),
                    (long) round(balanceAfterRepayment)));
            loanAmount = balanceAfterRepayment;
            balanceAfterRepayment -= (long) emi;
            //date change
            paymentDate = repaymentRequest.getTypeOfRepayment() == RepaymentType.MONTHLY
                    ? paymentDate.plusMonths(1)
                    : paymentDate.plusWeeks(1);
        }
        return entries;
    }
    public double calculateSimpleInterest(RepaymentRequest repaymentRequest){
        return (repaymentRequest.getLoanAmount() * repaymentRequest.getRateOfInterest() * (repaymentRequest.getTenure()/12.0)/100.0);
    }
    private double round(double value) {
        return Math.round(value * 100.0) / 100.0;
    }

}
