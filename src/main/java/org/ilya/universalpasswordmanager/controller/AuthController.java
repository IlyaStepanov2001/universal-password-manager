package org.ilya.universalpasswordmanager.controller;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.dto.AuthResponse;
import org.ilya.universalpasswordmanager.dto.LoginRequest;
import org.ilya.universalpasswordmanager.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/universal-password-manager")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest loginRequest) {
        try {
            authService.authenticate(loginRequest.getUsername(), loginRequest.getPassword());
            return ResponseEntity.ok(new AuthResponse("Пользователь " + loginRequest.getUsername() + " авторизован успешно!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
