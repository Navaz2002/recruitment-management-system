package com.navaz.rms.dtos.responses;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class JwtTokenResponse {

    private String accessToken;

}
