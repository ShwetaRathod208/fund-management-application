package com.example.fund_management_application.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.example.fund_management_application.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);
}
