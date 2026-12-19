package com.example.fund_management_application.dao;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.example.fund_management_application.entity.Employee;
import com.example.fund_management_application.repository.EmployeeRepository;

@Repository
public class EmployeeDAO {

    private final EmployeeRepository repository;

    public EmployeeDAO(EmployeeRepository repository) {
        this.repository = repository;
    }

    public Employee save(Employee employee) {
        return repository.save(employee);
    }

    public List<Employee> findAll() {
        return repository.findAll();
    }

    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }

    public boolean existsByEmail(String email) {
        return repository.existsByEmail(email);
    }

    public void delete(Employee employee) {
        repository.delete(employee);
    }
}
