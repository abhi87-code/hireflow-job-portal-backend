package com.hireflow.hireflow.jobportal.service;

import com.hireflow.hireflow.jobportal.dto.*;
import com.hireflow.hireflow.jobportal.entity.*;
import com.hireflow.hireflow.jobportal.enums.ApplicationStatus;
import com.hireflow.hireflow.jobportal.enums.JobStatus;
import com.hireflow.hireflow.jobportal.exception.BadRequestException;
import com.hireflow.hireflow.jobportal.exception.ResourceNotFoundException;
import com.hireflow.hireflow.jobportal.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;
    private final JobApplicationRepository applicationRepository;

    public ApplicationResponse applyJob(ApplyJobRequest request, String candidateEmail) {

        User candidate = userRepository.findByEmail(candidateEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));

        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        if (job.getStatus() != JobStatus.OPEN) {
            throw new BadRequestException("Job is closed");
        }

        boolean alreadyApplied =
                applicationRepository.existsByJobIdAndCandidateId(
                        job.getId(), candidate.getId());

        if (alreadyApplied) {
            throw new BadRequestException("Already applied for this job");
        }

        JobApplication application = new JobApplication();
        application.setJob(job);
        application.setCandidate(candidate);
        application.setResumeUrl(request.getResumeUrl());
        application.setApplicationStatus(ApplicationStatus.APPLIED);
        application.setAppliedDate(LocalDateTime.now());

        JobApplication saved = applicationRepository.save(application);

        return new ApplicationResponse(
                saved.getId(),
                job.getId(),
                saved.getApplicationStatus(),
                saved.getAppliedDate()
        );
    }

    public List<ApplicationResponse> myApplications(String candidateEmail) {

        User candidate = userRepository.findByEmail(candidateEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));

        return applicationRepository.findAll().stream()
                .filter(app -> app.getCandidate().getId().equals(candidate.getId()))
                .map(app -> new ApplicationResponse(
                        app.getId(),
                        app.getJob().getId(),
                        app.getApplicationStatus(),
                        app.getAppliedDate()))
                .toList();
    }
}
