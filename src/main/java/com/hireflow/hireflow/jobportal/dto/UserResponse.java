package com.hireflow.hireflow.jobportal.dto;

import com.hireflow.hireflow.jobportal.enums.Role;
import com.hireflow.hireflow.jobportal.enums.UserStatus;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserResponse {
    private Long id;
    private String name;
    private String email;
    private Role role;
    private UserStatus status;
}
