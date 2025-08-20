package com.petworld.exception.handler;

import com.petworld.exception.UnauthorisedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(UsernameNotFoundException.class)
    public ResponseEntity<Map<String, String>> handle(UsernameNotFoundException usernameNotFoundException){
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("Tittle", "Error Processing Request");
        hashMap.put("Detail", usernameNotFoundException.getLocalizedMessage());
        return new ResponseEntity<>(hashMap, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(UnauthorisedException.class)
    public ResponseEntity<Map<String, String>> handleUnAuthorisedException(Exception exception) {
        Map<String, String> hashMap = new HashMap<>();
        hashMap.put("status", String.valueOf(HttpStatus.UNAUTHORIZED.value()));
        hashMap.put("error", "Unauthorized");
        hashMap.put("message", exception.getLocalizedMessage());
        return new ResponseEntity<>(hashMap, HttpStatus.UNAUTHORIZED);
    }
}
