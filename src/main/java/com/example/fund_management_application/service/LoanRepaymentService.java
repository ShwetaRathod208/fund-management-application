package com.example.fund_management_application.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.fund_management_application.dao.FundDAO;
import com.example.fund_management_application.dao.LoanApplicationDAO;
import com.example.fund_management_application.dao.LoanRepaymentDAO;
import com.example.fund_management_application.entity.Fund;
import com.example.fund_management_application.entity.LoanApplication;
import com.example.fund_management_application.entity.LoanRepayment;
import com.example.fund_management_application.entity.LoanStatus;
import com.example.fund_management_application.exception.ResourceNotFoundException;

@Service
public class LoanRepaymentService {

    private final LoanRepaymentDAO repaymentDAO;
    private final LoanApplicationDAO loanDAO;
    private final FundDAO fundDAO;

    public LoanRepaymentService(
            LoanRepaymentDAO repaymentDAO,
            LoanApplicationDAO loanDAO,
            FundDAO fundDAO) {

        this.repaymentDAO = repaymentDAO;
        this.loanDAO = loanDAO;
        this.fundDAO = fundDAO;
    }

    @Transactional
    public LoanRepayment makePayment(Long loanId, LoanRepayment repayment) {

        LoanApplication loan = loanDAO.findById(loanId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found"));

        if (loan.getLoanStatus() != LoanStatus.APPROVED) {
            throw new IllegalStateException("Loan is not active");
        }

        BigDecimal amount = repayment.getPaymentAmount();

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Payment must be positive");
        }

        if (amount.compareTo(loan.getOutstandingBalance()) > 0) {
            throw new IllegalArgumentException("Payment exceeds outstanding balance");
        }

        Fund fund = fundDAO.findById(1L)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Fund not initialized"));

        loan.setOutstandingBalance(
                loan.getOutstandingBalance().subtract(amount));

        fund.setAvailableFund(
                fund.getAvailableFund().add(amount));

        fund.setTotalRepaid(
                fund.getTotalRepaid().add(amount));

        if (loan.getOutstandingBalance().compareTo(BigDecimal.ZERO) == 0) {
            loan.setLoanStatus(LoanStatus.COMPLETED);
        }

        repayment.setRepaymentId(null);
        repayment.setPaymentDate(null);
        repayment.setLoanApplication(loan);

        loanDAO.save(loan);
        fundDAO.save(fund);

        return repaymentDAO.save(repayment);
    }

    public List<LoanRepayment> getPaymentHistory(Long loanId) {

        loanDAO.findById(loanId)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Loan not found"));

        return repaymentDAO.findByLoanId(loanId);
    }
}
