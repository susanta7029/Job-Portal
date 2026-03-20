package com.jobportal.dto.resume;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ResumeResponse {
    private Long id;
    private Long userId;
    private String fileUrl;
}
