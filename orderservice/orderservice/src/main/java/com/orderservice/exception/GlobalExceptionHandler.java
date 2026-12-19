package com.orderservice.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler ( ResponseStatusException.class)
    public ResponseEntity<Map<String,Object>> handleResponseStatus (
            ResponseStatusException ex
    ){

        Map<String, Object> response = new HashMap<>();
        response.put("status", 503);
        response.put("error" , "service unavailable");
        response.put("message" , "Product service is currently unavailable. Please try again later");

        return ResponseEntity.status(ex.getStatusCode()).body(response);
    }

}
