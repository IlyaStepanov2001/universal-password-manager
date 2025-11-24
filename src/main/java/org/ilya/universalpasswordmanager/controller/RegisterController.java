package org.ilya.universalpasswordmanager.controller;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.dto.AuthResponse;
import org.ilya.universalpasswordmanager.dto.UserDTO;
import org.ilya.universalpasswordmanager.service.RegisterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/universal-password-manager")
public class RegisterController {

    private final RegisterService registerService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UserDTO userDTO) {
        try {
            registerService.register(userDTO);
            return ResponseEntity.ok(new AuthResponse("Пользователь " + userDTO.getUsername() + " зарегистрирован успешно!"));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
