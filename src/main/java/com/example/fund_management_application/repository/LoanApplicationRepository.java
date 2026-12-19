package com.example.fund_management_application.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.fund_management_application.entity.LoanApplication;
import com.example.fund_management_application.entity.LoanStatus;

public interface LoanApplicationRepository extends JpaRepository<LoanApplication, Long> {

    List<LoanApplication> findByEmployeeEmployeeId(Long employeeId);

    List<LoanApplication> findByLoanStatus(LoanStatus loanStatus);
}
