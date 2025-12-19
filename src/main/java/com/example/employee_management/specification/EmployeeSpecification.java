package com.example.employee_management.specification;

import com.example.employee_management.entity.Employee;

import jakarta.persistence.criteria.Expression;
import jakarta.persistence.criteria.Predicate;

import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {

        public static Specification<Employee> departmentContains(List<String> departments) {
                return (root, query, cb) -> {

                Expression<String> dep = root.join("department").get("name").as(String.class);

                List<Predicate> predicates = new ArrayList<>();
                for (String d : departments) {
                        predicates.add(
                                cb.like(
                                        cb.lower(dep),
                                        "%" + d.toLowerCase() + "%"
                                )
                        );
                }

                return cb.or(predicates.toArray(new Predicate[0]));
                };
        }

        public static Specification<Employee> projectContains(List<String> projects) {
                return (root, query, cb) -> {

                Expression<String> proj = root.join("projects").get("name").as(String.class);

                List<Predicate> predicates = new ArrayList<>();
                for (String p : projects) {
                        predicates.add(
                                cb.like(
                                        cb.lower(proj),
                                        "%" + p.toLowerCase() + "%"
                                )
                        );
                }

                return cb.or(predicates.toArray(new Predicate[0]));
                };
        }


        public static Specification<Employee> performanceScore(
                Integer score, LocalDate reviewDate) {

                return (root, query, cb) ->
                        cb.and(
                                cb.equal(root.join("performanceReviews").get("score"), score),
                                cb.equal(root.join("performanceReviews").get("reviewDate"), reviewDate)
                        );
        }
}
