package com.example.fund_management_application.service;


import java.math.BigDecimal;
import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.fund_management_application.dao.FundDAO;
import com.example.fund_management_application.dao.LoanApplicationDAO;
import com.example.fund_management_application.entity.Fund;
import com.example.fund_management_application.entity.LoanApplication;
import com.example.fund_management_application.entity.LoanStatus;
import com.example.fund_management_application.exception.ResourceNotFoundException;

@Service
public class LoanApprovalService {

    private final LoanApplicationDAO loanDAO;
    private final FundDAO fundDAO;

    public LoanApprovalService(LoanApplicationDAO loanDAO, FundDAO fundDAO) {
        this.loanDAO = loanDAO;
        this.fundDAO = fundDAO;
    }

    @Transactional
    public LoanApplication approveLoan(Long loanId, BigDecimal amount) {

        LoanApplication loan = loanDAO.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found"));

        if (loan.getLoanStatus() != LoanStatus.PENDING) {
            throw new IllegalStateException("Loan is not pending");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0 ||
                amount.compareTo(loan.getRequestedAmount()) > 0) {
            throw new IllegalArgumentException("Invalid approved amount");
        }

        Fund fund = fundDAO.findById(1L)
                .orElseThrow(() -> new ResourceNotFoundException("Fund not initialized"));

        if (fund.getAvailableFund().compareTo(amount) < 0) {
            throw new IllegalStateException("Insufficient fund");
        }

        fund.setAvailableFund(fund.getAvailableFund().subtract(amount));
        fund.setTotalDisbursed(fund.getTotalDisbursed().add(amount));

        loan.setApprovedAmount(amount);
        loan.setOutstandingBalance(amount);
        loan.setLoanStatus(LoanStatus.APPROVED);
        loan.setApprovalDate(LocalDateTime.now());

        fundDAO.save(fund);

        return loanDAO.save(loan);
    }

    @Transactional
    public LoanApplication rejectLoan(Long loanId) {

        LoanApplication loan = loanDAO.findById(loanId)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found"));

        if (loan.getLoanStatus() != LoanStatus.PENDING) {
            throw new IllegalStateException("Loan is not pending");
        }

        loan.setLoanStatus(LoanStatus.REJECTED);

        return loanDAO.save(loan);
    }
}
