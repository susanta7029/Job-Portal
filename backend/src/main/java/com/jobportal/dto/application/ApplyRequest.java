package com.jobportal.dto.application;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ApplyRequest {
    @NotNull
    private Long jobId;
}
