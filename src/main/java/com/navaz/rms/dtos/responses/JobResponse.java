package com.navaz.rms.dtos.responses;

import lombok.Data;

@Data
public class JobResponse {

    private Long id;
    private String title;
    private String description;
    private int totalApplications;
    private String companyName;

}
