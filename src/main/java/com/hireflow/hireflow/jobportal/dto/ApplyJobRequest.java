package com.hireflow.hireflow.jobportal.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ApplyJobRequest {
    private Long jobId;
    private String resumeUrl;
}
