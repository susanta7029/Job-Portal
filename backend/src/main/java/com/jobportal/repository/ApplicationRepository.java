package com.jobportal.repository;

import com.jobportal.entity.Application;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {
    boolean existsByUserAndJob(User user, Job job);
    List<Application> findByUser(User user);
    List<Application> findByJobRecruiter(User recruiter);
    Optional<Application> findByIdAndJobRecruiter(Long id, User recruiter);
}
