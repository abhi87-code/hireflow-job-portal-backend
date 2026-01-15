package com.hireflow.hireflow.jobportal.dto;

import com.hireflow.hireflow.jobportal.enums.ApplicationStatus;
import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor   // optional but safe

public class ApplicantResponse {
    private Long applicationId;
    private Long candidateId;
    private String candidateEmail;
    private ApplicationStatus status;
    private LocalDateTime appliedDate;
}
