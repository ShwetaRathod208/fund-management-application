package com.example.fund_management_application.controller;



import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.fund_management_application.entity.Employee;
import com.example.fund_management_application.service.EmployeeService;
import com.example.fund_management_application.util.ApiResponse;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public ApiResponse addEmployee(@RequestBody Employee employee) {
        return new ApiResponse("Employee added successfully",
                service.addEmployee(employee));
    }

    @GetMapping
    public List<Employee> getAllEmployees() {
        return service.getAllEmployees();
    }

    @GetMapping("/{id}")
    public Employee getEmployeeById(@PathVariable Long id) {
        return service.getEmployeeById(id);
    }

    @PutMapping("/{id}")
    public ApiResponse updateEmployee(
            @PathVariable Long id,
            @RequestBody Employee employee) {

        return new ApiResponse("Employee updated successfully",
                service.updateEmployee(id, employee));
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteEmployee(@PathVariable Long id) {
        service.deleteEmployee(id);
        return new ApiResponse("Employee deleted successfully", null);
    }
}
