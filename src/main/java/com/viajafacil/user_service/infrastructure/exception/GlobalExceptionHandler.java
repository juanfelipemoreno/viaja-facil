package com.viajafacil.user_service.infrastructure.exception;

import io.swagger.v3.oas.models.responses.ApiResponse;
import lombok.Builder;
import lombok.Data;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiResponse<Object>> handleApiException(ApiException ex){

        return ResponseEntity.badRequest().body(
                    ApiResponse.builder()
                            .success(false)
                            .data(null)
                            .error(ErrorResponse.builder()
                                    .code(ex.getCode())
                                    .message(ex.getMessage())
                                    .build()
                                    )
                            .build()
        );
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleGeneralException(Exception ex) {

        ex.printStackTrace();

        return ResponseEntity.internalServerError().body(
                ApiResponse.builder()
                        .success(false)
                        .data(null)
                        .error(ErrorResponse.builder()
                                .code("INTERNAL_ERROR")
                                .message(ex.getMessage())
                                .build())
                        .build()
        );
    }

    @Data
    @Builder
    public static class ApiResponse<T> {
        private boolean success;
        private T data;
        private ErrorResponse error;
    }

    @Data
    @Builder
    public static class ErrorResponse {
        private String code;
        private String message;
    }
}


