package com.viajafacil.user_service.application.controller;

import com.viajafacil.user_service.application.dto.LoginRequest;
import com.viajafacil.user_service.application.dto.LoginResponse;
import com.viajafacil.user_service.application.dto.RegisterRequest;
import com.viajafacil.user_service.application.dto.RegisterResponse;
import com.viajafacil.user_service.application.service.AuthService;
import com.viajafacil.user_service.infrastructure.exception.GlobalExceptionHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.viajafacil.user_service.infrastructure.exception.GlobalExceptionHandler.ApiResponse;

@RestController
@RequestMapping("/api/v1/auth")
@AllArgsConstructor
@Tag(name = "Autenticacion", description = "Autenticacion de usuarios")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    @Operation(summary = "Registrar un nuevo usuario", description = "Permite registrar un nuevo usuario en el sistema")
    public RegisterResponse register(@RequestBody @Valid RegisterRequest request) {
        return authService.register(request);
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody LoginRequest request) {
        LoginResponse response = authService.login(request);

        return ResponseEntity.ok(
                ApiResponse.<LoginResponse>builder()
                        .success(true)
                        .data(response)
                        .build()
        );
    }

}
