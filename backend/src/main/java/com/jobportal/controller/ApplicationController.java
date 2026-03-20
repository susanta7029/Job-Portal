package com.jobportal.controller;

import com.jobportal.dto.application.ApplicationResponse;
import com.jobportal.dto.application.ApplyRequest;
import com.jobportal.dto.application.UpdateApplicationStatusRequest;
import com.jobportal.entity.Role;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.UserService;
import com.jobportal.util.SecurityUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;
    private final UserService userService;

    @PostMapping
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<ApplicationResponse> apply(@Valid @RequestBody ApplyRequest request) {
        var candidate = userService.getByEmail(SecurityUtil.currentUserEmail());
        return ResponseEntity.ok(applicationService.apply(candidate, request.getJobId()));
    }

    @GetMapping("/candidate")
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<List<ApplicationResponse>> candidateApplications() {
        var candidate = userService.getByEmail(SecurityUtil.currentUserEmail());
        return ResponseEntity.ok(applicationService.candidateApplications(candidate));
    }

    @GetMapping("/recruiter")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<List<ApplicationResponse>> recruiterApplications() {
        var recruiter = userService.getByEmail(SecurityUtil.currentUserEmail());
        return ResponseEntity.ok(applicationService.recruiterApplications(recruiter));
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('RECRUITER')")
    public ResponseEntity<ApplicationResponse> updateStatus(
            @PathVariable Long id,
            @Valid @RequestBody UpdateApplicationStatusRequest request
    ) {
        var recruiter = userService.getByEmail(SecurityUtil.currentUserEmail());
        return ResponseEntity.ok(applicationService.updateStatus(id, request.getStatus(), recruiter));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('ADMIN', 'RECRUITER', 'CANDIDATE')")
    public ResponseEntity<Void> deleteApplication(@PathVariable Long id) {
        var user = userService.getByEmail(SecurityUtil.currentUserEmail());
        applicationService.deleteById(id, user, user.getRole() == Role.ADMIN);
        return ResponseEntity.noContent().build();
    }
}
