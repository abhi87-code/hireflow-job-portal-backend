package com.hireflow.hireflow.jobportal.dto;

import com.hireflow.hireflow.jobportal.enums.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class ApplicationResponse {
    private Long applicationId;
    private Long jobId;
    private ApplicationStatus status;
    private LocalDateTime appliedDate;
}
