package kh.edu.istad.m2restapi.exception;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@Builder
public class RestErrorResponse<T> {
    private LocalDateTime timeStamp;
    private String message;
    private Integer status;
    private T details;
}
