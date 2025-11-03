package com.assignment.repayment.controller;

import com.assignment.repayment.model.RepaymentRequest;
import com.assignment.repayment.model.RepaymentScheduleEntry;
import com.assignment.repayment.service.RepaymentScheduleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("repayment")
public class RepaymentController {
    @Autowired
    RepaymentScheduleService repaymentScheduleService;
    @GetMapping("/emi")
    public ResponseEntity<List<RepaymentScheduleEntry>> repaymentSchedule(@Valid @RequestBody RepaymentRequest repaymentRequest){
        return new ResponseEntity<>(repaymentScheduleService.generateRepaymentSchedule(repaymentRequest), HttpStatus.OK);
    }
}
