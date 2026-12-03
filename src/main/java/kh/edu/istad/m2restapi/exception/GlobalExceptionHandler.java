package kh.edu.istad.m2restapi.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleResponseStatus(ResponseStatusException e) {

        
        RestErrorResponse<?> response = RestErrorResponse.builder()
                .message("Business logic error, please check")
                .status(e.getStatusCode().value())
                .timeStamp(LocalDateTime.now())
                .details(e.getReason())
                .build();

        return ResponseEntity.status(e.getStatusCode())
                .body(response);
    }

}
