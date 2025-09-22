package com.example.library_management.entity;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ApiResponse<T> {

    private T content;
    private String message;
    private boolean Success;

    public static <T> ResponseEntity<ApiResponse<T>> buildResponse(T content) {
        return buildResponse(content, null, HttpStatus.OK);

    }

    public static <T> ResponseEntity<ApiResponse<T>> buildResponse(T content, HttpStatus status) {
        return buildResponse(content, null, status);
    }

    public static <T> ResponseEntity<ApiResponse<T>> buildResponse(T content, String message, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(
                        ApiResponse.<T>builder()
                                .Success(status.is2xxSuccessful())
                                .content(content)
                                .message(message)
                                .build());
    }

    public static <T> ResponseEntity<ApiResponse<T>> buildError(String message, HttpStatus status) {
        return ResponseEntity.status(status)
                .body(ApiResponse.<T>builder()
                        .Success(false)
                        .content(null)
                        .message(message)
                        .build());
    }

    public static <T> ApiResponse<T> buildError(String message) {
        return ApiResponse.<T>builder()
                .Success(false)
                .content(null)
                .message(message)
                .build();
    }
}
