package com.example.fund_management_application.service;


import java.math.BigDecimal;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.fund_management_application.dao.FundDAO;
import com.example.fund_management_application.entity.Fund;
import com.example.fund_management_application.exception.ResourceNotFoundException;

@Service
public class FundService {

    private final FundDAO fundDAO;

    public FundService(FundDAO fundDAO) {
        this.fundDAO = fundDAO;
    }

    @Transactional
    public Fund initializeFund(BigDecimal amount) {

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Fund amount must be positive");
        }

        if (fundDAO.findById(1L).isPresent()) {
            throw new IllegalStateException("Fund is already initialized");
        }

        Fund fund = new Fund();
        fund.setFundId(1L);
        fund.setTotalFund(amount);
        fund.setAvailableFund(amount);
        fund.setTotalDisbursed(BigDecimal.ZERO);
        fund.setTotalRepaid(BigDecimal.ZERO);

        return fundDAO.save(fund);
    }

    public Fund getFund() {
        return fundDAO.findById(1L)
                .orElseThrow(() -> new ResourceNotFoundException("Fund not initialized"));
    }
}

