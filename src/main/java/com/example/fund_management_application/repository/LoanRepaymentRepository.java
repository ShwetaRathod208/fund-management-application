package com.example.fund_management_application.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.fund_management_application.entity.LoanRepayment;

public interface LoanRepaymentRepository extends JpaRepository<LoanRepayment, Long> {

    List<LoanRepayment> findByLoanApplicationLoanIdOrderByPaymentDateDesc(Long loanId);
}
