package com.hireflow.hireflow.jobportal.controller;

import com.hireflow.hireflow.jobportal.dto.*;
import com.hireflow.hireflow.jobportal.service.ApplicationService;
import com.hireflow.hireflow.jobportal.service.JobService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/candidate/applications")
@RequiredArgsConstructor
public class CandidateController {

    private final ApplicationService applicationService;
    private final JobService jobService;

    @PostMapping
    public ApplicationResponse applyJob(
            @RequestBody ApplyJobRequest request,
            Authentication authentication) {

        System.out.println("EMAIL = " + authentication.getName());
        System.out.println("AUTHORITIES = " + authentication.getAuthorities());

        return applicationService.applyJob(
                request, authentication.getName());
    }

    @GetMapping
    public List<ApplicationResponse> myApplications(
            Authentication authentication) {

        return applicationService.myApplications(authentication.getName());
    }

    @GetMapping("/jobs")
    public List<JobResponse> viewAllJobs() {
        return jobService.getAllOpenJobs();
    }

}
