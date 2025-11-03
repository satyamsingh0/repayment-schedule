package com.assignment.repayment.exception;

public class ErrorResponse {
    private String message;
    private Integer status;

    public ErrorResponse(String message, Integer status) {
        this.message = message;
        this.status = status;
    }
    public String getMessage() {
        return message;
    }
    public Integer getStatus() {
        return status;
    }
}
