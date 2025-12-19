package com.example.employee_management.dto;

import java.time.LocalDate;

public class PerformanceReviewDTO {

    private LocalDate reviewDate;
    private Integer score;
    private String comments;

    public PerformanceReviewDTO(LocalDate reviewDate, Integer score, String comments) {
        this.reviewDate = reviewDate;
        this.score = score;
        this.comments = comments;
    }

    public LocalDate getReviewDate() { return reviewDate; }
    public Integer getScore() { return score; }
    public String getComments() { return comments; }
}
