package com.navaz.rms.dtos.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class LoginUserRequest {

     @NotNull(message = "Email is required")
     @NotBlank(message = "Email is required")
     private String email;

     @NotNull(message = "Password is required")
     @NotBlank(message = "Password is required")
     private String password;

}
