package com.navaz.rms.controllers;

import com.navaz.rms.dtos.requests.CreateJobRequest;
import com.navaz.rms.dtos.responses.ErrorResponse;
import com.navaz.rms.dtos.responses.JobResponse;
import com.navaz.rms.exceptions.JobAlreadyExistsException;
import com.navaz.rms.exceptions.JobNotFoundException;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.services.AdminService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@AllArgsConstructor
@RestController
@RequestMapping("/admins")
public class AdminController {

    private final AdminService adminService;

    @PostMapping("/job")
    public ResponseEntity<?> createJob(@Valid @RequestBody CreateJobRequest createJobRequest, UriComponentsBuilder uriComponentsBuilder) {

        if (createJobRequest == null) return ResponseEntity.badRequest().body(new ErrorResponse("Job details required"));

        JobResponse jobResponse = adminService.createJob(createJobRequest);
        URI uri = uriComponentsBuilder.path("/jobs/{id}").buildAndExpand(jobResponse.getId()).toUri();

        return ResponseEntity.created(uri).body(jobResponse);


    }

    @GetMapping("/jobs/{jobId}")
    public ResponseEntity<?> getJobWithApplicants(@PathVariable(name = "jobId") Long jobId) {

        if (jobId == null || jobId <= 0) return ResponseEntity.badRequest().body(new ErrorResponse("Provide valid Job id"));

        return ResponseEntity.ok(adminService.getJobWithApplicants(jobId));

    }

    @GetMapping("/applicants/{applicantId}")
    public ResponseEntity<?> getApplicant(@PathVariable(name = "applicantId") Long applicantId) {

        if (applicantId == null || applicantId <= 0) return ResponseEntity.badRequest().body(new ErrorResponse("Provide valid applicant id"));

        return ResponseEntity.ok(adminService.getApplicant(applicantId));

    }





    @ExceptionHandler(JobAlreadyExistsException.class)
    public ResponseEntity<ErrorResponse> handleJobAlreadyExistsException(JobAlreadyExistsException e) {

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
