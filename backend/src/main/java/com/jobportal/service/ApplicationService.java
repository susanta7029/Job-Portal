package com.jobportal.service;

import com.jobportal.dto.application.ApplicationResponse;
import com.jobportal.entity.Application;
import com.jobportal.entity.ApplicationStatus;
import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.exception.BadRequestException;
import com.jobportal.exception.ResourceNotFoundException;
import com.jobportal.repository.ApplicationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final JobService jobService;
    private final EmailService emailService;

    public ApplicationResponse apply(User candidate, Long jobId) {
        Job job = jobService.getJobEntity(jobId);

        if (applicationRepository.existsByUserAndJob(candidate, job)) {
            throw new BadRequestException("You already applied for this job");
        }

        Application application = Application.builder()
                .user(candidate)
                .job(job)
                .status(ApplicationStatus.APPLIED)
                .build();

        Application saved = applicationRepository.save(application);
        emailService.sendApplicationNotification(job.getRecruiter().getEmail(), candidate.getName(), job.getTitle());
        log.info("User {} applied to job {}", candidate.getEmail(), jobId);

        return toResponse(saved);
    }

    public List<ApplicationResponse> candidateApplications(User candidate) {
        return applicationRepository.findByUser(candidate)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public List<ApplicationResponse> recruiterApplications(User recruiter) {
        return applicationRepository.findByJobRecruiter(recruiter)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ApplicationResponse updateStatus(Long applicationId, ApplicationStatus status, User recruiter) {
        Application application = applicationRepository.findByIdAndJobRecruiter(applicationId, recruiter)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found or unauthorized"));

        application.setStatus(status);
        return toResponse(applicationRepository.save(application));
    }

    public void deleteById(Long id, User requester, boolean isAdmin) {
        Application app = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        if (!isAdmin && !app.getUser().getId().equals(requester.getId())
                && !app.getJob().getRecruiter().getId().equals(requester.getId())) {
            throw new AccessDeniedException("Not allowed");
        }

        applicationRepository.delete(app);
    }

    private ApplicationResponse toResponse(Application app) {
        return ApplicationResponse.builder()
                .id(app.getId())
                .userId(app.getUser().getId())
                .userName(app.getUser().getName())
                .jobId(app.getJob().getId())
                .jobTitle(app.getJob().getTitle())
                .status(app.getStatus())
                .appliedDate(app.getAppliedDate())
                .build();
    }
}
