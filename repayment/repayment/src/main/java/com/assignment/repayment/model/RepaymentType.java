package com.assignment.repayment.model;

import com.assignment.repayment.exception.InvalidRepaymentType;
import com.fasterxml.jackson.annotation.JsonCreator;

import java.util.Arrays;

public enum RepaymentType {
    MONTHLY,
    WEEKLY;

    @JsonCreator
    public static RepaymentType fromString(String value) {
        return Arrays.stream(RepaymentType.values())
                .filter(type -> type.name().equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new InvalidRepaymentType("Repayment Type should be monthly or weekly"));
    }
}
