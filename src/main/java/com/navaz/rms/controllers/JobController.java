package com.navaz.rms.controllers;

import com.navaz.rms.dtos.responses.ErrorResponse;
import com.navaz.rms.dtos.responses.JobResponse;
import com.navaz.rms.exceptions.JobAlreadyAppliedException;
import com.navaz.rms.exceptions.JobNotFoundException;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.services.JobService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    @GetMapping("")
    public ResponseEntity<List<JobResponse>> getAllJobs() {

        return ResponseEntity.ok(jobService.getAllJobs());

    }

    @PreAuthorize("hasRole('APPLICANT')")
    @PostMapping("/apply")
    public ResponseEntity<?> applyForJobById(@RequestParam(name = "jobId") Long jobId) {

        if (jobId == null || jobId <=0 ) return ResponseEntity.badRequest().body(new ErrorResponse("Provide valid job id."));

        return ResponseEntity.ok(jobService.applyForJobById(jobId));

    }



    @ExceptionHandler(JobAlreadyAppliedException.class)
    public ResponseEntity<ErrorResponse> handleJobAlreadyAppliedException(JobAlreadyAppliedException e) {

        return ResponseEntity.status(HttpStatus.CONFLICT).body(
                new ErrorResponse(e.getMessage())
        );

    }

    @ExceptionHandler(JobNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleJobNotFoundException(JobNotFoundException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(e.getMessage())
        );

    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(UserNotFoundException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(e.getMessage())
        );

    }


}
