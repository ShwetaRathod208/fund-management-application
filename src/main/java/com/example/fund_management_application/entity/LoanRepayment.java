package com.example.fund_management_application.entity;


import java.math.BigDecimal;
import java.time.LocalDateTime;

import jakarta.persistence.*;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class LoanRepayment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long repaymentId;

    private BigDecimal paymentAmount;

    private String paymentMode;

    private LocalDateTime paymentDate;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private LoanApplication loanApplication;

    @PrePersist
    public void setPaymentDate() {
        paymentDate = LocalDateTime.now();
    }
}
