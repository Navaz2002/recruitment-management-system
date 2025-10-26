package com.navaz.rms.controllers;

import com.navaz.rms.configurations.JwtConfig;
import com.navaz.rms.dtos.requests.LoginUserRequest;
import com.navaz.rms.dtos.responses.ErrorResponse;
import com.navaz.rms.dtos.responses.JwtTokenResponse;
import com.navaz.rms.entities.User;
import com.navaz.rms.exceptions.UserNotFoundException;
import com.navaz.rms.repositories.UserRepository;
import com.navaz.rms.services.JwtService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/auth")
public class AuthenticationController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final JwtConfig jwtConfig;


    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginUserRequest loginUserRequest, HttpServletResponse httpServletResponse) {

        if (loginUserRequest == null) return ResponseEntity.badRequest().body(new ErrorResponse("Credentials required for login"));

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginUserRequest.getEmail(), loginUserRequest.getPassword())
        );

        User user = userRepository.findByEmail(loginUserRequest.getEmail()).orElseThrow(() -> new UserNotFoundException("User not found"));

        String accessToken  = jwtService.generateAccessToken(user);

        String refreshToken = jwtService.generateRefreshToken(user);

        Cookie cookie = new Cookie("refreshToken", refreshToken);
        cookie.setHttpOnly(true);
        cookie.setSecure(true);
        cookie.setPath("/auth/refresh");
        cookie.setMaxAge(jwtConfig.getRefreshTokenExpiration());
        httpServletResponse.addCookie(cookie);

        return ResponseEntity.ok("accessToken : " +accessToken);

    }

    @PostMapping("/refresh")
    public ResponseEntity<JwtTokenResponse> refresh(@CookieValue(value = "refreshToken") String refreshToken) {

        if (! jwtService.isValid(refreshToken)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        User user = userRepository.findById(jwtService.getUserId(refreshToken)).orElseThrow(() -> new UserNotFoundException("User not found"));
        String accessToken = jwtService.generateAccessToken(user);

        return ResponseEntity.ok(new JwtTokenResponse(accessToken));

    }


    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErrorResponse> handleBadCredentialsException(BadCredentialsException e) {

        return ResponseEntity.badRequest().body(new ErrorResponse("Invalid credentials."));

    }

    @ExceptionHandler(UserNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleUserNotFoundException(UserNotFoundException e) {

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                new ErrorResponse(e.getMessage())
        );


    }

}
