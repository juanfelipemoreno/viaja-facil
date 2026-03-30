package com.viajafacil.user_service.application.controller;

import com.viajafacil.user_service.application.dto.LoginRequest;
import com.viajafacil.user_service.application.dto.LoginResponse;
import com.viajafacil.user_service.application.dto.RegisterRequest;
import com.viajafacil.user_service.application.dto.RegisterResponse;
import com.viajafacil.user_service.application.service.AuthService;
import com.viajafacil.user_service.infrastructure.exception.GlobalExceptionHandler.ApiResponse;
import com.viajafacil.user_service.infrastructure.persistence.entity.User;
import com.viajafacil.user_service.infrastructure.persistence.repository.UserRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@AllArgsConstructor
@Tag(name = "Usuarios", description = "Control de usuarios")
public class UserController {

    private final UserRepository userRepository;

    @GetMapping
    @Operation(summary = "Obtener todos los usuarios", description = "Permite obtener todos los usuarios")
    public ResponseEntity<ApiResponse<List<RegisterResponse>>> getAll() {
        List<User> users = userRepository.findAll();

        return ResponseEntity.ok(
                ApiResponse.<List<RegisterResponse>>builder()
                        .success(true)
                        .data(users.stream().map(
                            user -> RegisterResponse.builder()
                                .id(user.getId())
                                .email(user.getEmail())
                                .build()).toList())
                        .build()
        );
    }

}
