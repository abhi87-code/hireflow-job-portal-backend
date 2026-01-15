//package com.hireflow.hireflow.jobportal.config;
//
//import com.hireflow.hireflow.jobportal.entity.User;
//import com.hireflow.hireflow.jobportal.enums.Role;
//import com.hireflow.hireflow.jobportal.enums.UserStatus;
//import com.hireflow.hireflow.jobportal.repository.UserRepository;
//import lombok.RequiredArgsConstructor;
//import org.springframework.boot.CommandLineRunner;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.crypto.password.PasswordEncoder;
//
//@Configuration
//@RequiredArgsConstructor
//public class AdminSeeder implements CommandLineRunner {
//
//    private final UserRepository userRepository;
//    private final PasswordEncoder passwordEncoder;
//
//    @Override
//    public void run(String... args) {
//        if (userRepository.findByEmail("admin@test.com").isEmpty()) {
//
//            User admin = new User();
//            admin.setName("Admin User");
//            admin.setEmail("admin@test.com");
//            admin.setPassword(passwordEncoder.encode("password"));
//            admin.setRole(Role.ADMIN);
//            admin.setStatus(UserStatus.ACTIVE);
//
//            userRepository.save(admin);
//        }
//    }
//}
