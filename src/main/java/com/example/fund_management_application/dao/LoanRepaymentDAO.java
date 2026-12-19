package com.example.fund_management_application.dao;


import java.util.List;

import org.springframework.stereotype.Repository;

import com.example.fund_management_application.entity.LoanRepayment;
import com.example.fund_management_application.repository.LoanRepaymentRepository;

@Repository
public class LoanRepaymentDAO {

    private final LoanRepaymentRepository repository;

    public LoanRepaymentDAO(LoanRepaymentRepository repository) {
        this.repository = repository;
    }

    public LoanRepayment save(LoanRepayment repayment) {
        return repository.save(repayment);
    }

    public List<LoanRepayment> findByLoanId(Long loanId) {
        return repository.findByLoanApplicationLoanIdOrderByPaymentDateDesc(loanId);
    }
}

