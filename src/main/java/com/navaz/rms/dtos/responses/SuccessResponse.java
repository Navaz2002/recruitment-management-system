package com.navaz.rms.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class SuccessResponse extends JobResponse {

    private String message;

}
