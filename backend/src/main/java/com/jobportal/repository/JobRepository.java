package com.jobportal.repository;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;

public interface JobRepository extends JpaRepository<Job, Long> {
    Page<Job> findByRecruiter(User recruiter, Pageable pageable);

    @Query("""
            SELECT j FROM Job j
            WHERE (:location IS NULL OR LOWER(j.location) LIKE LOWER(CONCAT('%', :location, '%')))
              AND (:minSalary IS NULL OR j.salary >= :minSalary)
              AND (:maxSalary IS NULL OR j.salary <= :maxSalary)
              AND (:keyword IS NULL OR LOWER(j.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
                OR LOWER(j.description) LIKE LOWER(CONCAT('%', :keyword, '%')))
            """)
    Page<Job> search(String location, BigDecimal minSalary, BigDecimal maxSalary, String keyword, Pageable pageable);
}
