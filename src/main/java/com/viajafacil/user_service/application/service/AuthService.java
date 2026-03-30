package com.viajafacil.user_service.application.service;

import com.viajafacil.user_service.application.dto.LoginRequest;
import com.viajafacil.user_service.application.dto.LoginResponse;
import com.viajafacil.user_service.application.dto.RegisterRequest;
import com.viajafacil.user_service.application.dto.RegisterResponse;
import com.viajafacil.user_service.infrastructure.exception.ApiException;
import com.viajafacil.user_service.infrastructure.persistence.entity.Role;
import com.viajafacil.user_service.infrastructure.persistence.entity.User;
import com.viajafacil.user_service.infrastructure.persistence.entity.UserStatus;
import com.viajafacil.user_service.infrastructure.persistence.repository.RoleRepository;
import com.viajafacil.user_service.infrastructure.persistence.repository.UserRepository;
import com.viajafacil.user_service.infrastructure.persistence.repository.UserStatusRepository;
import com.viajafacil.user_service.infrastructure.security.JwtService;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final UserStatusRepository userStatusRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public RegisterResponse register(RegisterRequest request){

        /**VALIDACIONES**/
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email ya existe");
        }

        if(userRepository.existsByPhone(request.getPhone())){
            throw new RuntimeException("Telefono ya existe");
        }

        //Obtener estado pendiente por email
        UserStatus status = userStatusRepository.findById(1)
                .orElseThrow(() -> new RuntimeException("Estado PENDIENTE no encontrado"));

        Role role = roleRepository.findById(2)
                .orElseThrow(() -> new RuntimeException("Rol USUARIO no encontrado"));

        //Crear usuario
        User user = User.builder()
                .id(UUID.randomUUID())
                .name(request.getName())
                .surname(request.getSurname())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .phone(request.getPhone())
                .status(status)
                .roles(Set.of(role))
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return RegisterResponse.builder()
                .id(user.getId())
                .email(user.getEmail())
                .build();
    }

    public LoginResponse login(LoginRequest request){

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new ApiException("USER_NOT_FOUNT", "Usuario no encontrado"));

        if(!passwordEncoder.matches(request.getPassword(), user.getPassword()))
            throw new ApiException("INVALID_CREDENTIALS", "Credenciales inválidas");

        if(!user.getStatus().getName().equals("ACTIVE")){
            throw new ApiException("USER_NOT_ACTIVE", "Usuario no esta activo");
        }

        String roles = user.getRoles()
                .stream()
                .map(Role::getName)
                .reduce((r1, r2) -> r1 + "," + r2)
                .orElse("");

        String token = jwtService.generateToken(user, roles);

        return LoginResponse.builder()
                .token(token)
                .build();
    }
}
