package com.hireflow.hireflow.jobportal.controller;

import com.hireflow.hireflow.jobportal.dto.*;
import com.hireflow.hireflow.jobportal.service.RecruiterApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recruiter/applications")
@RequiredArgsConstructor
public class RecruiterApplicationController {

    private final RecruiterApplicationService service;

    @GetMapping("/job/{jobId}")
    public List<ApplicantResponse> viewApplicants(
            @PathVariable Long jobId,
            Authentication authentication) {

        return service.viewApplicants(jobId, authentication.getName());
    }

    @PutMapping("/{applicationId}/status")
    public String updateStatus(
            @PathVariable Long applicationId,
            @RequestBody UpdateApplicationStatusRequest request,
            Authentication authentication) {

        service.updateStatus(applicationId, request, authentication.getName());
        return "Application status updated";
    }
}
