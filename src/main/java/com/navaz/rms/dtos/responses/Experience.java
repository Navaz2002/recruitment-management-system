package com.navaz.rms.dtos.responses;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.Setter;

import java.util.List;


@JsonIgnoreProperties(ignoreUnknown = true)
@Setter
@Getter
public class Experience{

    private String title;
    private String organization;
    private List<String> dates;

}
