package com.navaz.rms.services;

import com.navaz.rms.dtos.responses.JobResponse;
import com.navaz.rms.dtos.responses.SuccessResponse;
import com.navaz.rms.entities.Job;
import com.navaz.rms.entities.Profile;
import com.navaz.rms.entities.User;
import com.navaz.rms.exceptions.JobAlreadyAppliedException;
import com.navaz.rms.exceptions.JobNotFoundException;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.mappers.JobMapper;
import com.navaz.rms.repositories.JobRepository;
import com.navaz.rms.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@Service
public class JobService {

    private final JobRepository jobRepository;
    private JobMapper jobMapper;
    private final UserRepository userRepository;
    private final CurrentUserService currentUserService;


    public List<JobResponse> getAllJobs() {

        Iterable<Job> jobs = jobRepository.findAll();

        List<Job> allJobs = new ArrayList<>();

        for (Job job : jobs) {
            allJobs.add(job);
        }

        return jobMapper.toDtoList(allJobs);

    }


    @Transactional
    public SuccessResponse applyForJobById(Long jobId) {

        Job job = jobRepository.findById(jobId).orElseThrow(() -> new JobNotFoundException("Job not found"));

        Long userId = currentUserService.getCurrentUserId();
        User user = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        Profile profile = user.getProfile();
        if(profile.getJobs().contains(job)) {

            throw new JobAlreadyAppliedException("Applied to job already");

        }

        profile.getJobs().add(job);
        job.setTotalApplications(job.getTotalApplications() + 1);

        return new SuccessResponse("Submitted successfully");

    }
}
