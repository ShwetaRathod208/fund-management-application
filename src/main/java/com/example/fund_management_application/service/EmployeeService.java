package com.example.fund_management_application.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.fund_management_application.dao.EmployeeDAO;
import com.example.fund_management_application.entity.Employee;
import com.example.fund_management_application.exception.DuplicateResourceException;
import com.example.fund_management_application.exception.ResourceNotFoundException;

@Service
public class EmployeeService {

    private final EmployeeDAO employeeDAO;

    public EmployeeService(EmployeeDAO employeeDAO) {
        this.employeeDAO = employeeDAO;
    }

    public Employee addEmployee(Employee employee) {

        if (employeeDAO.existsByEmail(employee.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }

        employee.setEmployeeId(null);
        employee.setCreatedAt(null);

        return employeeDAO.save(employee);
    }

    public List<Employee> getAllEmployees() {
        return employeeDAO.findAll();
    }

    public Employee getEmployeeById(Long id) {
        return employeeDAO.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found"));
    }

    public Employee updateEmployee(Long id, Employee updatedEmployee) {

        Employee employee = getEmployeeById(id);

        employee.setEmployeeName(updatedEmployee.getEmployeeName());
        employee.setEmail(updatedEmployee.getEmail());
        employee.setDepartment(updatedEmployee.getDepartment());
        employee.setDesignation(updatedEmployee.getDesignation());
        employee.setSalary(updatedEmployee.getSalary());

        return employeeDAO.save(employee);
    }

    public void deleteEmployee(Long id) {

        Employee employee = getEmployeeById(id);

        if (employee.getLoanApplications() != null &&
                !employee.getLoanApplications().isEmpty()) {
            throw new IllegalStateException("Cannot delete employee with loan applications");
        }

        employeeDAO.delete(employee);
    }
}
