package com.example.fund_management_application.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.fund_management_application.entity.LoanRepayment;
import com.example.fund_management_application.service.LoanRepaymentService;
import com.example.fund_management_application.util.ApiResponse;

@RestController
@RequestMapping("/api/repayments")
public class LoanRepaymentController {

    private final LoanRepaymentService service;

    public LoanRepaymentController(LoanRepaymentService service) {
        this.service = service;
    }

    @PostMapping("/loan/{loanId}")
    public ApiResponse makePayment(
            @PathVariable Long loanId,
            @RequestBody LoanRepayment repayment) {

        return new ApiResponse("Payment successful",
                service.makePayment(loanId, repayment));
    }

    @GetMapping("/loan/{loanId}")
    public List<LoanRepayment> getPaymentHistory(
            @PathVariable Long loanId) {

        return service.getPaymentHistory(loanId);
    }
}
