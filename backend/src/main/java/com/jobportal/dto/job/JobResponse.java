package com.jobportal.dto.job;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@Builder
public class JobResponse {
    private Long id;
    private String title;
    private String description;
    private String location;
    private BigDecimal salary;
    private Long recruiterId;
    private String recruiterName;
    private LocalDateTime createdAt;
}
