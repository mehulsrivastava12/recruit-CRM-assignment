package com.example.employee_management.service;

import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.entity.Employee;

import java.time.LocalDate;
import java.util.List;

public interface EmployeeService {

    List<Employee> getEmployees(
            List<String> departments,
            List<String> projects,
            Integer score,
            LocalDate reviewDate
    );

    EmployeeResponseDTO getEmployeeDetails(Long id);
}

