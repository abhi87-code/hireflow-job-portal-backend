package com.hireflow.hireflow.jobportal.service;

import com.hireflow.hireflow.jobportal.dto.*;
import com.hireflow.hireflow.jobportal.entity.User;
import com.hireflow.hireflow.jobportal.enums.UserStatus;
import com.hireflow.hireflow.jobportal.exception.BadRequestException;
import com.hireflow.hireflow.jobportal.repository.UserRepository;
import com.hireflow.hireflow.jobportal.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;

    public void register(RegisterRequest request) {

        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            throw new BadRequestException("Email already registered");

        }

        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setRole(request.getRole());
        user.setStatus(UserStatus.ACTIVE);

        userRepository.save(user);
    }

    public LoginResponse login(LoginRequest request) {

        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword())
        );

        String token = jwtUtil.generateToken(
                request.getEmail(),
                auth.getAuthorities().iterator().next().getAuthority()
        );

        return new LoginResponse(token);
    }
}
