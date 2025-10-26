package com.navaz.rms.mappers;

import com.navaz.rms.dtos.requests.SignupUserRequest;
import com.navaz.rms.dtos.responses.ApplicantResponse;
import com.navaz.rms.dtos.responses.ProfileResponse;
import com.navaz.rms.dtos.responses.UserResponse;
import com.navaz.rms.entities.Profile;
import com.navaz.rms.entities.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UserMapper {

    User toEntity(SignupUserRequest signupUserRequest);

    UserResponse toDto(User user);

    @Mapping(source = "profile.phone", target = "phone")
    @Mapping(source = "profile.education", target = "education")
    @Mapping(source = "profile.experience", target = "experience")
    @Mapping(source = "profile.skills", target = "skills")
    ApplicantResponse toApplicantDto(User applicant);

    ProfileResponse toProfileDto(Profile profile);

}
