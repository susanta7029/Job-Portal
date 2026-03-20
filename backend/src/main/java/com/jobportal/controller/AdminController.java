package com.jobportal.controller;

import com.jobportal.dto.user.UserResponse;
import com.jobportal.entity.Role;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import com.jobportal.util.SecurityUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {

    private final UserService userService;
    private final JobService jobService;

    @GetMapping("/users")
    public ResponseEntity<List<UserResponse>> users() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @DeleteMapping("/users/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        var admin = userService.getByEmail(SecurityUtil.currentUserEmail());
        if (admin.getRole() == Role.ADMIN && admin.getId().equals(id)) {
            return ResponseEntity.badRequest().build();
        }
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/jobs/{id}")
    public ResponseEntity<Void> deleteJob(@PathVariable Long id) {
        var admin = userService.getByEmail(SecurityUtil.currentUserEmail());
        jobService.delete(id, admin, true);
        return ResponseEntity.noContent().build();
    }
}
