package com.example.fund_management_application.service;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.fund_management_application.dao.EmployeeDAO;
import com.example.fund_management_application.dao.LoanApplicationDAO;
import com.example.fund_management_application.entity.Employee;
import com.example.fund_management_application.entity.LoanApplication;
import com.example.fund_management_application.entity.LoanStatus;
import com.example.fund_management_application.exception.ResourceNotFoundException;

@Service
public class LoanApplicationService {

    private final LoanApplicationDAO loanDAO;
    private final EmployeeDAO employeeDAO;

    public LoanApplicationService(
            LoanApplicationDAO loanDAO, EmployeeDAO employeeDAO) {
        this.loanDAO = loanDAO;
        this.employeeDAO = employeeDAO;
    }

    @Transactional
    public LoanApplication applyForLoan(Long employeeId, LoanApplication loan) {

        Employee employee = employeeDAO.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));

        if (loan.getRequestedAmount() == null ||
                loan.getRequestedAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Loan amount must be positive");
        }

        loan.setLoanId(null);
        loan.setEmployee(employee);
        loan.setLoanStatus(LoanStatus.PENDING);
        loan.setApprovedAmount(BigDecimal.ZERO);
        loan.setOutstandingBalance(BigDecimal.ZERO);
        loan.setApprovalDate(null);
        loan.setApplicationDate(null);

        return loanDAO.save(loan);
    }

    public List<LoanApplication> getAllLoans() {
        return loanDAO.findAll();
    }

    public LoanApplication getLoanById(Long id) {
        return loanDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Loan not found"));
    }

    public List<LoanApplication> getEmployeeLoans(Long employeeId) {
        return loanDAO.findByEmployeeId(employeeId);
    }

    public List<LoanApplication> getPendingLoans() {
        return loanDAO.findByStatus(LoanStatus.PENDING);
    }
}
