package com.example.fund_management_application.dao;

import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.fund_management_application.entity.Fund;
import com.example.fund_management_application.repository.FundRepository;

@Repository
public class FundDAO {

    private final FundRepository repository;

    public FundDAO(FundRepository repository) {
        this.repository = repository;
    }

    public Fund save(Fund fund) {
        return repository.save(fund);
    }

    public Optional<Fund> findById(Long id) {
        return repository.findById(id);
    }
}
