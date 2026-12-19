package com.example.fund_management_application.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.fund_management_application.entity.LoanApplication;
import com.example.fund_management_application.entity.LoanStatus;
import com.example.fund_management_application.repository.LoanApplicationRepository;

@Repository
public class LoanApplicationDAO {

    private final LoanApplicationRepository repository;

    public LoanApplicationDAO(LoanApplicationRepository repository) {
        this.repository = repository;
    }

    public LoanApplication save(LoanApplication loan) {
        return repository.save(loan);
    }

    public List<LoanApplication> findAll() {
        return repository.findAll();
    }

    public Optional<LoanApplication> findById(Long id) {
        return repository.findById(id);
    }

    public List<LoanApplication> findByEmployeeId(Long employeeId) {
        return repository.findByEmployeeEmployeeId(employeeId);
    }

    public List<LoanApplication> findByStatus(LoanStatus status) {
        return repository.findByLoanStatus(status);
    }
}
