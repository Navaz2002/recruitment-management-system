package com.navaz.rms.dtos.requests;

import com.navaz.rms.entities.Role;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignupUserRequest {

    @NotNull
    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9 ]+$", message = "Name must contain only letters ans digits only")
    @Size(min = 2, max = 55, message = "Name must contain minimum of 2 characters and maximum 55 characters")
    private String name;

    @NotNull(message = "email is required")
    @NotBlank(message = "email is required")
    @Pattern(regexp = "^[a-zA-Z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,63}$"
            , message = "Invalid email format")
    @Size(min = 6, max = 254, message = "Email length must be in between 6 and 254")
    private String email;

    @NotNull(message = "password is required")
    @NotBlank(message = "password is required")
    @Pattern(regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{}|;:'\",.<>/?]).{8,}$"
            ,message = "Password must have at least 8 characters, including uppercase, lowercase, number, and special character")
    private String password;

    @NotNull(message = "Profile headline is required")
    @NotBlank(message = "Profile headline is required")
    private String profileHeadline;

    @NotNull(message = "Address is required")
    @NotBlank(message = "Address is required")
    private String address;

    @NotNull(message = "User type is required")
    private Role role;

}
