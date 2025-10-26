package com.navaz.rms.dtos.responses;

import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String name;
    private String email;
    private String profileHeadline;
    private String address;

}
