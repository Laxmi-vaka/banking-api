package com.banking.bankingapi.controller;

import com.banking.bankingapi.dto.LoginDto;
import com.banking.bankingapi.dto.RegisterDto;
import com.banking.bankingapi.model.User;
import com.banking.bankingapi.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authservice;

    public AuthController(AuthService authservice){
        this.authservice=authservice;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterDto dto){
        User user = authservice.register(dto);
        return ResponseEntity.ok(new AuthResponse(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                null
        ));

    }
    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginDto dto){
        String token = authservice.login(dto);
        return ResponseEntity.ok(new AuthResponse(
            null,
            null,
            dto.getEmail(),
            token
        ));
    }
    record AuthResponse(Long id, String fullName, String email, String token){}
}
