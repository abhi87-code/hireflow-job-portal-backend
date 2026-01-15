package com.hireflow.hireflow.jobportal.dto;

import com.hireflow.hireflow.jobportal.enums.JobStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class JobResponse {
    private Long id;
    private  String title;
    private String location;
    private int experience;
    private JobStatus status;
}
