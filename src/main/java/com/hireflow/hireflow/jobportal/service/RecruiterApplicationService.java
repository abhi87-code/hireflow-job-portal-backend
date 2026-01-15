package com.hireflow.hireflow.jobportal.service;

import com.hireflow.hireflow.jobportal.dto.*;
import com.hireflow.hireflow.jobportal.entity.*;
import com.hireflow.hireflow.jobportal.exception.ResourceNotFoundException;
import com.hireflow.hireflow.jobportal.exception.UnauthorizedException;
import com.hireflow.hireflow.jobportal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RecruiterApplicationService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final JobApplicationRepository applicationRepository;

    public List<ApplicantResponse> viewApplicants(Long jobId, String recruiterEmail) {

        User recruiter = userRepository.findByEmail(recruiterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found"));

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (!job.getRecruiter().getId().equals(recruiter.getId())) {
            throw new UnauthorizedException("Unauthorized access to job");
        }

        return applicationRepository.findByJobId(jobId)
                .stream()
                .map(app -> new ApplicantResponse(
                        app.getId(),
                        app.getCandidate().getId(),
                        app.getCandidate().getEmail(),
                        app.getApplicationStatus(),
                        app.getAppliedDate()
                ))
                .toList();
    }

    public void updateStatus(Long applicationId,
                             UpdateApplicationStatusRequest request,
                             String recruiterEmail) {

        User recruiter = userRepository.findByEmail(recruiterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found"));

        JobApplication app = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        if (!app.getJob().getRecruiter().getId().equals(recruiter.getId())) {
            throw new UnauthorizedException("Unauthorized access to application");
        }

        app.setApplicationStatus(request.getStatus());
        applicationRepository.save(app);
    }
}
