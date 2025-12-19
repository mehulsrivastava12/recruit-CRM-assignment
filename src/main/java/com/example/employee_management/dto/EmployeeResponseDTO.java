package com.example.employee_management.dto;

import java.util.List;

public class EmployeeResponseDTO {

    private Long id;
    private String name;
    private String email;
    private String department;
    private List<String> projects;
    private List<PerformanceReviewDTO> last3Reviews;

    public EmployeeResponseDTO(Long id, String name, String email,
                               String department, List<String> projects,
                               List<PerformanceReviewDTO> last3Reviews) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.projects = projects;
        this.last3Reviews = last3Reviews;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getDepartment() {
        return department;
    }

    public List<String> getProjects() {
        return projects;
    }

    public List<PerformanceReviewDTO> getLast3Reviews() {
        return last3Reviews;
    }
}

