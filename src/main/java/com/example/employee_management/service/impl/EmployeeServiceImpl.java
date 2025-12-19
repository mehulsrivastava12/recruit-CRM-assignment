package com.example.employee_management.service.impl;

import com.example.employee_management.dto.EmployeeResponseDTO;
import com.example.employee_management.dto.PerformanceReviewDTO;
import com.example.employee_management.entity.Employee;
import com.example.employee_management.exception.ResourceNotFoundException;
import com.example.employee_management.repository.EmployeeRepository;
import com.example.employee_management.repository.PerformanceReviewRepository;
import com.example.employee_management.service.EmployeeService;
import com.example.employee_management.specification.EmployeeSpecification;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final PerformanceReviewRepository reviewRepository;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository,
                               PerformanceReviewRepository reviewRepository) {
        this.employeeRepository = employeeRepository;
        this.reviewRepository = reviewRepository;
    }

    @Override
    public List<Employee> getEmployees(List<String> departments,
                                       List<String> projects,
                                       Integer score,
                                       LocalDate reviewDate) {

        Specification<Employee> spec = Specification.where(null);

        if (departments != null)
            spec = spec.and(EmployeeSpecification.departmentContains(departments));

        if (projects != null)
            spec = spec.and(EmployeeSpecification.projectContains(projects));

        if (score != null && reviewDate != null)
            spec = spec.and(EmployeeSpecification.performanceScore(score, reviewDate));

        return employeeRepository.findAll(spec);
    }

    @Override
    public EmployeeResponseDTO getEmployeeDetails(Long id) {

        Employee emp = employeeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Employee not found with id: " + id));

        List<PerformanceReviewDTO> reviews =
                reviewRepository.findTop3ByEmployeeIdOrderByReviewDateDesc(id)
                        .stream()
                        .map(r -> new PerformanceReviewDTO(
                                r.getReviewDate(),
                                r.getScore(),
                                r.getReviewComments()))
                        .collect(Collectors.toList());

        return new EmployeeResponseDTO(
                emp.getId(),
                emp.getName(),
                emp.getEmail(),
                emp.getDepartment().getName(),
                emp.getProjects().stream().map(p -> p.getName()).toList(),
                reviews
        );
    }
}

