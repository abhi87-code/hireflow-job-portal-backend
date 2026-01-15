package com.hireflow.hireflow.jobportal.controller;

import com.hireflow.hireflow.jobportal.dto.JobRequest;
import com.hireflow.hireflow.jobportal.dto.JobResponse;
import com.hireflow.hireflow.jobportal.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recruiter/jobs")
@RequiredArgsConstructor
public class RecruiterController {
    private final JobService jobService;

    @PostMapping
    public JobResponse createJob(
            @RequestBody JobRequest jobRequest,
            Authentication authentication){
        String email=authentication.getName();
        return jobService.createJob(jobRequest,email);
    }

    @GetMapping
    public List<JobResponse> myJobs(Authentication authentication) {

        System.out.println("AUTH NAME = " + authentication.getName());
        System.out.println("AUTHORITIES = " + authentication.getAuthorities());
        String email = authentication.getName();
        return jobService.getMyJobs(email);
    }
}
