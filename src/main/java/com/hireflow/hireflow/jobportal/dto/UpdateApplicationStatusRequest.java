package com.hireflow.hireflow.jobportal.dto;

import com.hireflow.hireflow.jobportal.enums.ApplicationStatus;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateApplicationStatusRequest {
    private ApplicationStatus status;
}
