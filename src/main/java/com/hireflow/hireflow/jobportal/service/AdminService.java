package com.hireflow.hireflow.jobportal.service;

import com.hireflow.hireflow.jobportal.dto.UserResponse;
import com.hireflow.hireflow.jobportal.entity.User;
import com.hireflow.hireflow.jobportal.enums.UserStatus;
import com.hireflow.hireflow.jobportal.exception.ResourceNotFoundException;
import com.hireflow.hireflow.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AdminService {

    private final UserRepository userRepository;

    public List<UserResponse> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(u -> new UserResponse(
                        u.getId(),
                        u.getName(),
                        u.getEmail(),
                        u.getRole(),
                        u.getStatus()
                ))
                .toList();
    }

    public void blockUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setStatus(UserStatus.BLOCKED);
        userRepository.save(user);
    }

    public void unblockUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        user.setStatus(UserStatus.ACTIVE);
        userRepository.save(user);
    }
}
