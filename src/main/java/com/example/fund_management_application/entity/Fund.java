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
public class Fund {

    @Id
    private Long fundId;

    private BigDecimal totalFund;

    private BigDecimal availableFund;

    private BigDecimal totalDisbursed;

    private BigDecimal totalRepaid;

    private LocalDateTime lastUpdated;

    @PrePersist
    @PreUpdate
    public void updateDate() {
        lastUpdated = LocalDateTime.now();
    }
}

