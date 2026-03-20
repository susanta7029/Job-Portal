package com.jobportal.controller;

import com.jobportal.dto.resume.ResumeResponse;
import com.jobportal.service.ResumeService;
import com.jobportal.service.UserService;
import com.jobportal.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
public class ResumeController {

    private final ResumeService resumeService;
    private final UserService userService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<ResumeResponse> uploadResume(@RequestPart("file") MultipartFile file) {
        var candidate = userService.getByEmail(SecurityUtil.currentUserEmail());
        return ResponseEntity.ok(resumeService.upload(candidate, file));
    }
}
