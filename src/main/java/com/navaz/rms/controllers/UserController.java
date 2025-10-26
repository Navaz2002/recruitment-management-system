package com.navaz.rms.controllers;

import com.navaz.rms.dtos.requests.SignupUserRequest;
import com.navaz.rms.dtos.responses.ErrorResponse;
import com.navaz.rms.dtos.responses.UserResponse;
import com.navaz.rms.exceptions.BadInputException;
import com.navaz.rms.exceptions.InternalServerException;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.services.UserService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.util.UriComponentsBuilder;

import java.io.IOException;
import java.net.URI;

@AllArgsConstructor
@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;


    @PostMapping("/signup")
    public ResponseEntity<?> signUp(@Valid  @RequestBody SignupUserRequest signupUserRequest, UriComponentsBuilder uriComponentsBuilder) {

        if (signupUserRequest == null) return ResponseEntity.badRequest().body("Sign up details required");

        UserResponse userResponse = userService.signUp(signupUserRequest);
        URI uri = uriComponentsBuilder.path("/users/{id}").buildAndExpand(userResponse.getId()).toUri();

        return ResponseEntity.created(uri).body(userResponse);

    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadFile(
            @RequestParam("file") MultipartFile file) throws IOException {

        if (file.isEmpty()) return ResponseEntity.badRequest().body(new ErrorResponse("File is required"));

        userService.saveResume(file);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }




    @ExceptionHandler(IOException.class)
    public ResponseEntity<ErrorResponse> handleIOException(IOException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(e.getMessage())
        );

    }
    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(UserNotFoundException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(e.getMessage())
        );

    }

    @ExceptionHandler(InternalServerException.class)
    public ResponseEntity<ErrorResponse> handleInternalServerException(InternalServerException e) {

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ErrorResponse(e.getMessage())
        );

    }

    @ExceptionHandler(BadInputException.class)
    public ResponseEntity<ErrorResponse> handleBadInputException(BadInputException e) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(e.getMessage())
        );

    }

}
