package com.navaz.rms.dtos.responses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;


import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
@Data
public class ResumeParserResponse {

    private String name;
    private String email;
    private String phone;
    private List<String> skills;
    private List<Education> education;
    private List<Experience> experience;

}


