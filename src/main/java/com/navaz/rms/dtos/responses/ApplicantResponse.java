package com.navaz.rms.dtos.responses;

import lombok.Data;

@Data
public class ApplicantResponse {

    private Long id;
    private String name;
    private String email;
    private String profileHeadline;
    private String address;
    private String phone;
    private String education;
    private String skills;
    private String experience;

}
