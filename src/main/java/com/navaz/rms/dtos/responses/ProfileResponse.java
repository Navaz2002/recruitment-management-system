package com.navaz.rms.dtos.responses;

import lombok.Data;

@Data
public class ProfileResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String education;
    private String skills;
    private String experience;

}
