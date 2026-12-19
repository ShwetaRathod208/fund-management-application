package com.example.fund_management_application.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long employeeId;

    private String employeeName;
    private String email;
    private String department;
    private String designation;
    private BigDecimal salary;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy = "employee")
    private List<LoanApplication> loanApplications;

    @PrePersist
    public void setCreatedAt() {
        createdAt = LocalDateTime.now();
    }
}