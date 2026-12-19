package com.example.fund_management_application.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.*;

import com.example.fund_management_application.service.LoanApprovalService;
import com.example.fund_management_application.util.ApiResponse;

@RestController
@RequestMapping("/api/loans")
public class LoanApprovalController {

    private final LoanApprovalService service;

    public LoanApprovalController(LoanApprovalService service) {
        this.service = service;
    }

    @PutMapping("/{loanId}/approve")
    public ApiResponse approveLoan(
            @PathVariable Long loanId,
            @RequestParam BigDecimal approvedAmount) {

        return new ApiResponse("Loan approved successfully",
                service.approveLoan(loanId, approvedAmount));
    }

    @PutMapping("/{loanId}/reject")
    public ApiResponse rejectLoan(@PathVariable Long loanId) {

        return new ApiResponse("Loan rejected successfully",
                service.rejectLoan(loanId));
    }
}
