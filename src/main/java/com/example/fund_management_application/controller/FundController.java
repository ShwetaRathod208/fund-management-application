package com.example.fund_management_application.controller;

import java.math.BigDecimal;

import org.springframework.web.bind.annotation.*;

import com.example.fund_management_application.entity.Fund;
import com.example.fund_management_application.service.FundService;
import com.example.fund_management_application.util.ApiResponse;

@RestController
@RequestMapping("/api/funds")
public class FundController {

    private final FundService service;

    public FundController(FundService service) {
        this.service = service;
    }

    @PostMapping("/initialize")
    public ApiResponse initializeFund(@RequestParam BigDecimal amount) {

        return new ApiResponse("Fund initialized successfully",
                service.initializeFund(amount));
    }

    @GetMapping
    public Fund getFund() {
        return service.getFund();
    }
}
