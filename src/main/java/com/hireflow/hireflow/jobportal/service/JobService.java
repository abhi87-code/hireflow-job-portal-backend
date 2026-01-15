package com.hireflow.hireflow.jobportal.service;

import com.hireflow.hireflow.jobportal.dto.*;
import com.hireflow.hireflow.jobportal.entity.Job;
import com.hireflow.hireflow.jobportal.entity.User;
import com.hireflow.hireflow.jobportal.enums.JobStatus;
import com.hireflow.hireflow.jobportal.exception.ResourceNotFoundException;
import com.hireflow.hireflow.jobportal.repository.JobRepository;
import com.hireflow.hireflow.jobportal.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {

    private final JobRepository jobRepository;
    private final UserRepository userRepository;

    public JobResponse createJob(JobRequest request, String recruiterEmail) {

        User recruiter = userRepository.findByEmail(recruiterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found"));

        Job job = new Job();
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setExperience(request.getExperience());
        job.setStatus(JobStatus.OPEN);
        job.setRecruiter(recruiter);

        Job saved = jobRepository.save(job);

        return new JobResponse(
                saved.getId(),
                saved.getTitle(),
                saved.getLocation(),
                saved.getExperience(),
                saved.getStatus()
        );
    }

    public List<JobResponse> getMyJobs(String recruiterEmail) {

        User recruiter = userRepository.findByEmail(recruiterEmail)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found"));

        return jobRepository.findByRecruiterId(recruiter.getId())
                .stream()
                .map(job -> new JobResponse(
                        job.getId(),
                        job.getTitle(),
                        job.getLocation(),
                        job.getExperience(),
                        job.getStatus()))
                .toList();
    }
    public List<JobResponse> getAllOpenJobs() {
        return jobRepository.findAll().stream()
                .filter(job -> job.getStatus() == JobStatus.OPEN)
                .map(job -> new JobResponse(
                        job.getId(),
                        job.getTitle(),
                        job.getLocation(),
                        job.getExperience(),
                        job.getStatus()
                ))
                .toList();
    }

}
