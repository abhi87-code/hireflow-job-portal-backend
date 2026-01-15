package com.hireflow.hireflow.jobportal.dto;

import com.hireflow.hireflow.jobportal.enums.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class RegisterRequest {
    private String name;
    private String email;
    private String password;
    private Role role; // RECRUITER or CANDIDATE
}
