package com.navaz.rms.dtos.responses;

import lombok.Data;

import java.util.Set;

@Data
public class JobWithApplicantsDto {

    private Long id;
    private String title;
    private String description;
    private int totalApplications;
    private String companyName;
    private Set<ProfileResponse> applicants;

}
