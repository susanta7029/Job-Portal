package com.jobportal.service;

import com.jobportal.dto.resume.ResumeResponse;
import com.jobportal.entity.Resume;
import com.jobportal.entity.User;
import com.jobportal.exception.BadRequestException;
import com.jobportal.repository.ResumeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ResumeService {

    private final ResumeRepository resumeRepository;

    @Value("${app.file.upload-dir}")
    private String uploadDir;

    public ResumeResponse upload(User user, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BadRequestException("File cannot be empty");
        }

        String extension = StringUtils.getFilenameExtension(file.getOriginalFilename());
        if (extension == null || !(extension.equalsIgnoreCase("pdf") || extension.equalsIgnoreCase("doc") || extension.equalsIgnoreCase("docx"))) {
            throw new BadRequestException("Only PDF/DOC/DOCX files are allowed");
        }

        try {
            Path uploadPath = Paths.get(uploadDir).toAbsolutePath().normalize();
            Files.createDirectories(uploadPath);

            String filename = user.getId() + "_" + UUID.randomUUID() + "." + extension;
            Path targetPath = uploadPath.resolve(filename);
            Files.copy(file.getInputStream(), targetPath, StandardCopyOption.REPLACE_EXISTING);

            String fileUrl = "/uploads/" + filename;
            Resume resume = resumeRepository.findByUser(user)
                    .map(existing -> {
                        existing.setFileUrl(fileUrl);
                        return existing;
                    })
                    .orElseGet(() -> Resume.builder().user(user).fileUrl(fileUrl).build());

            Resume saved = resumeRepository.save(resume);
            return ResumeResponse.builder()
                    .id(saved.getId())
                    .userId(user.getId())
                    .fileUrl(saved.getFileUrl())
                    .build();
        } catch (IOException ex) {
            throw new BadRequestException("Failed to upload resume");
        }
    }
}
