package com.example.fund_management_application.entity;


import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long loanId;

    private BigDecimal requestedAmount;

    private BigDecimal approvedAmount;

    private BigDecimal outstandingBalance;

    private String loanPurpose;

    @Enumerated(EnumType.STRING)
    private LoanStatus loanStatus;

    private LocalDateTime applicationDate;

    private LocalDateTime approvalDate;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    @OneToMany(mappedBy = "loanApplication")
    private List<LoanRepayment> repayments;

    @PrePersist
    public void setApplicationDate() {
        applicationDate = LocalDateTime.now();
    }
}

