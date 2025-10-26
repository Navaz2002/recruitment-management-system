package com.navaz.rms.services;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.navaz.rms.configurations.ApiLayerConfig;
import com.navaz.rms.dtos.requests.SignupUserRequest;
import com.navaz.rms.dtos.responses.Education;
import com.navaz.rms.dtos.responses.Experience;
import com.navaz.rms.dtos.responses.ResumeParserResponse;
import com.navaz.rms.dtos.responses.UserResponse;
import com.navaz.rms.entities.Profile;
import com.navaz.rms.entities.User;
import com.navaz.rms.exceptions.BadInputException;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.mappers.UserMapper;
import com.navaz.rms.repositories.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

@AllArgsConstructor
@Service
public class UserService implements UserDetailsService {

    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final CurrentUserService currentUserService;
    private final ApiLayerConfig apiLayerConfig;


    public UserResponse signUp(SignupUserRequest signupUserRequest) {

        User user = userMapper.toEntity(signupUserRequest);
        user.setEmail(user.getEmail().toLowerCase());
        user.setPassword(passwordEncoder.encode(user.getPassword()));

        Profile profile = new Profile();
        profile.setName(user.getName());
        profile.setEmail(user.getEmail());
        profile.setUser(user);

        user.setProfile(profile);



        userRepository.save(user);

        return userMapper.toDto(user);

    }

    @Override
    public UserDetails loadUserByUsername(String userEmail) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(userEmail).orElseThrow(() -> new UserNotFoundException("User not found"));

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getPassword(),
                Collections.emptyList()
        );
    }

    @Transactional
    public void saveResume(MultipartFile file) throws IOException {


        String contentType = file.getContentType();
        if (!isValidFileType(contentType)) {

            throw new BadInputException("Only PDF or DOCX files are allowed");

        }


        String uploadDir = "uploads/";
        String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
        Path path = Paths.get(uploadDir + fileName);


        String filePath = path.toString();

        long userId = currentUserService.getCurrentUserId();
        User user =userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

        Profile profile = user.getProfile();
        profile.setResumeFileAddress(filePath);


        RestTemplate restTemplate = new RestTemplate();


        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_OCTET_STREAM);
        headers.set("apikey", apiLayerConfig.getKey());

        ByteArrayResource resource = new ByteArrayResource(file.getBytes()) {
            @Override
            public String getFilename() {
                return file.getOriginalFilename();
            }
        };

        HttpEntity<ByteArrayResource> requestEntity = new HttpEntity<>(resource, headers);


        ResponseEntity<String> response = restTemplate.exchange(
                apiLayerConfig.getUrl(),
                HttpMethod.POST,
                requestEntity,
                String.class
        );

        String json = response.getBody();


        ObjectMapper mapper = new ObjectMapper();
        ResumeParserResponse resumeParserResponse = mapper.readValue(json, ResumeParserResponse.class);

        if (resumeParserResponse.getEducation() != null && !resumeParserResponse.getEducation().isEmpty()) {
            StringBuilder eduBuilder = new StringBuilder();
            for (Education edu : resumeParserResponse.getEducation()) {
                String name = edu.getName();
                String url = edu.getUrl();
                List<String> dates = edu.getDates();

                if (name != null && !name.isBlank()) {
                    eduBuilder.append(name);
                }

                if (url != null && !url.isBlank()) {
                    eduBuilder.append(" (").append(url).append(")");
                }

                if (dates != null && !dates.isEmpty()) {
                    eduBuilder.append(" [").append(String.join(", ", dates)).append("]");
                }

                eduBuilder.append("; ");
            }
            profile.setEducation(eduBuilder.toString());
        }

        if (resumeParserResponse.getSkills() != null && !resumeParserResponse.getSkills().isEmpty()) {
            String skillsStr = String.join(", ", resumeParserResponse.getSkills());
            profile.setSkills(skillsStr);
        }

        if (resumeParserResponse.getExperience() != null && !resumeParserResponse.getExperience().isEmpty()) {

            StringBuilder expBuilder = new StringBuilder();

            for (Experience exp : resumeParserResponse.getExperience()) {
                String organization = exp.getOrganization();
                String title = exp.getTitle();
                List<String> dates = exp.getDates();

                if (organization != null && !organization.isBlank()) {
                    expBuilder.append(organization);
                }

                if (title != null && !title.isBlank()) {
                    expBuilder.append(" (").append(title).append(")");
                }

                if (dates != null && !dates.isEmpty()) {
                    expBuilder.append(" [").append(String.join(", ", dates)).append("]");
                }

                expBuilder.append("; ");
            }

            profile.setExperience(expBuilder.toString());
        }


        if (resumeParserResponse.getPhone() != null && ! resumeParserResponse.getPhone().isBlank()) {

            profile.setPhone(resumeParserResponse.getPhone());

        }

//        if (resumeParserResponse.getEmail() != null && ! resumeParserResponse.getEmail().isBlank()) {
//
//            profile.setEmail(resumeParserResponse.getEmail());
//
//        }

//        if (resumeParserResponse.getName() != null && ! resumeParserResponse.getName().isBlank()) {
//
//            profile.setName(resumeParserResponse.getName());
//
//        }




    }


    private boolean isValidFileType(String contentType) {

        return "application/pdf".equals(contentType) ||
                "application/vnd.openxmlformats-officedocument.wordprocessingml.document".equals(contentType);

    }

}
