package com.example.fund_management_application.controller;


import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.fund_management_application.entity.LoanApplication;
import com.example.fund_management_application.service.LoanApplicationService;
import com.example.fund_management_application.util.ApiResponse;

@RestController
@RequestMapping("/api/loans")
public class LoanApplicationController {

    private final LoanApplicationService service;

    public LoanApplicationController(LoanApplicationService service) {
        this.service = service;
    }

    @PostMapping("/apply/{employeeId}")
    public ApiResponse applyForLoan(
            @PathVariable Long employeeId,
            @RequestBody LoanApplication loan) {

        return new ApiResponse("Loan application submitted successfully",
                service.applyForLoan(employeeId, loan));
    }

    @GetMapping
    public List<LoanApplication> getAllLoans() {
        return service.getAllLoans();
    }

    @GetMapping("/{id}")
    public LoanApplication getLoanById(@PathVariable Long id) {
        return service.getLoanById(id);
    }

    @GetMapping("/employee/{employeeId}")
    public List<LoanApplication> getEmployeeLoans(
            @PathVariable Long employeeId) {

        return service.getEmployeeLoans(employeeId);
    }

    @GetMapping("/pending")
    public List<LoanApplication> getPendingLoans() {
        return service.getPendingLoans();
    }
}
