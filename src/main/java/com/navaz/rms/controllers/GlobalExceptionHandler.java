package com.navaz.rms.controllers;

import com.navaz.rms.dtos.responses.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.multipart.MultipartException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(e.getMessage())
        );

    }


    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErrorResponse> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException e) {

        String param = e.getName();
        String expected = e.getRequiredType() != null ? e.getRequiredType().getName() : "Unknown";

        return ResponseEntity.badRequest().body(
                new ErrorResponse(" Invalid request data type for parameter : " + param + ", expected : " +expected)
        );

    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidException(
            MethodArgumentNotValidException e ) {

        Map<String, String> mp = new HashMap<>();

        e.getBindingResult().getFieldErrors().forEach(
                error -> mp.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.badRequest().body(mp);

    }

    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErrorResponse> handleAccessDeniedException(AccessDeniedException e) {

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(
                new ErrorResponse(e.getMessage())
        );
    }

    @ExceptionHandler(MissingServletRequestParameterException.class)
    public ResponseEntity<ErrorResponse> handleMissingServletRequestParameterException(MissingServletRequestParameterException e) {
        e.printStackTrace();
        return ResponseEntity.badRequest().body(
                new ErrorResponse(e.getMessage())
        );

    }

    @ExceptionHandler(MultipartException.class)
    public ResponseEntity<ErrorResponse> handleMultipartException(MultipartException e) {

        return ResponseEntity.badRequest().body(
                new ErrorResponse(e.getMessage())
        );

    }


    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleException(Exception e) {

        e.printStackTrace();
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                new ErrorResponse("Internal server error")
        );


    }
}
