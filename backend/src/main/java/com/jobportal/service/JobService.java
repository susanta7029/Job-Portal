package com.jobportal.service;

import com.jobportal.dto.job.JobRequest;
import com.jobportal.dto.job.JobResponse;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.JobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
@Slf4j
public class JobService {

    private final JobRepository jobRepository;

    public JobResponse create(JobRequest request, User recruiter) {
        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .location(request.getLocation())
                .salary(request.getSalary())
                .recruiter(recruiter)
                .build();

        Job saved = jobRepository.save(job);
        log.info("Job created id={} by recruiter={}", saved.getId(), recruiter.getEmail());
        return toResponse(saved);
    }

    public JobResponse update(Long jobId, JobRequest request, User recruiter) {
        Job job = getJobEntity(jobId);
        if (!job.getRecruiter().getId().equals(recruiter.getId())) {
            throw new AccessDeniedException("You can only update your own jobs");
        }

        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setSalary(request.getSalary());

        return toResponse(jobRepository.save(job));
    }

    public void delete(Long jobId, User recruiter, boolean isAdmin) {
        Job job = getJobEntity(jobId);

        if (!isAdmin && !job.getRecruiter().getId().equals(recruiter.getId())) {
            throw new AccessDeniedException("You can only delete your own jobs");
        }

        jobRepository.delete(job);
        log.info("Job deleted id={} by user={}", jobId, recruiter.getEmail());
    }

    public JobResponse getById(Long id) {
        return toResponse(getJobEntity(id));
    }

    public Page<JobResponse> search(
            String location,
            BigDecimal minSalary,
            BigDecimal maxSalary,
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        return jobRepository.search(location, minSalary, maxSalary, keyword, pageable)
                .map(this::toResponse);
    }

    public Page<JobResponse> getRecruiterJobs(User recruiter, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdAt").descending());
        return jobRepository.findByRecruiter(recruiter, pageable).map(this::toResponse);
    }

    public Job getJobEntity(Long id) {
        return jobRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with id: " + id));
    }

    private JobResponse toResponse(Job job) {
        return JobResponse.builder()
                .id(job.getId())
                .title(job.getTitle())
                .description(job.getDescription())
                .location(job.getLocation())
                .salary(job.getSalary())
                .recruiterId(job.getRecruiter().getId())
                .recruiterName(job.getRecruiter().getName())
                .createdAt(job.getCreatedAt())
                .build();
    }
}
