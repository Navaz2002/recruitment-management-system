package com.navaz.rms.services;

import com.navaz.rms.dtos.requests.CreateJobRequest;
import com.navaz.rms.dtos.responses.ApplicantResponse;
import com.navaz.rms.dtos.responses.JobResponse;
import com.navaz.rms.dtos.responses.JobWithApplicantsDto;
import com.navaz.rms.entities.Job;
import com.navaz.rms.entities.User;
import com.navaz.rms.exceptions.JobAlreadyExistsException;
import com.navaz.rms.exceptions.JobNotFoundException;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.mappers.JobMapper;
import com.navaz.rms.mappers.UserMapper;
import com.navaz.rms.repositories.JobRepository;
import com.navaz.rms.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@AllArgsConstructor
@Service
public class AdminService {

    private final UserRepository userRepository;
    private final JobMapper jobMapper;
    private final JobRepository jobRepository;
    private final CurrentUserService currentUserService;
    private final UserMapper userMapper;



    @Transactional
    public JobResponse createJob(CreateJobRequest createJobRequest) {

        Long userId = currentUserService.getCurrentUserId();
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("Admin not found"));

        if (jobRepository.existsByTitleAndCompanyName(createJobRequest.getTitle(), createJobRequest.getCompanyName())) {

            throw new JobAlreadyExistsException("A job with same title exists already for company "+createJobRequest.getCompanyName());

        }

        Job job = jobMapper.toEntity(createJobRequest);
        job.setUser(user);

        jobRepository.save(job);

        return jobMapper.toDto(job);


    }

    public JobWithApplicantsDto getJobWithApplicants(Long jobId) {

        Job job = jobRepository.findByIdWithProfiles(jobId).orElseThrow(() -> new JobNotFoundException("Job not found"));

        return jobMapper.toJobsWithApplicantsDto(job);


    }

    public ApplicantResponse getApplicant(Long applicantId) {

        User applicant = userRepository.findById(applicantId).orElseThrow(() -> new UserNotFoundException("Applicant not found"));

        return userMapper.toApplicantDto(applicant);

    }
}
