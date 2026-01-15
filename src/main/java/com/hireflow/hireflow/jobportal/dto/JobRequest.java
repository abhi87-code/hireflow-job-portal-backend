package com.hireflow.hireflow.jobportal.dto;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobRequest {

    private String title;
    private String description;
    private String location;
    private int experience;

}
