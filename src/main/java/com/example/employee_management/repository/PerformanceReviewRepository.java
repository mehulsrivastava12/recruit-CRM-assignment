package com.example.employee_management.repository;

import com.example.employee_management.entity.PerformanceReview;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface PerformanceReviewRepository
        extends JpaRepository<PerformanceReview, Long> {

    List<PerformanceReview>
    findTop3ByEmployeeIdOrderByReviewDateDesc(Long employeeId);
}
