package org.ilya.universalpasswordmanager.controller;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.dto.PasswordDto;
import org.ilya.universalpasswordmanager.dto.SiteCredentialsDTO;
import org.ilya.universalpasswordmanager.service.PasswordManagerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/universal-password-manager/passwords")
public class PasswordManagerController {

    private final PasswordManagerService passwordManagerService;

    @GetMapping
    public ResponseEntity<?> getSites() {
        return ResponseEntity.ok(passwordManagerService.getSites());
    }

    @GetMapping("/{url}")
    public ResponseEntity<?> getPasswords(@PathVariable String url) {
        return ResponseEntity.ok(passwordManagerService.getPasswords(url));
    }

    @PostMapping
    public ResponseEntity<?> addPassword(@RequestBody SiteCredentialsDTO credentialDto) {
        return ResponseEntity.ok(passwordManagerService.addCredential(credentialDto));
    }

    @DeleteMapping("/{passwordId}")
    public ResponseEntity<?> deletePassword(@PathVariable Long passwordId) {
        passwordManagerService.deletePassword(passwordId);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PutMapping
    public ResponseEntity<?> editPassword( @RequestBody PasswordDto passwordDto) {
        passwordManagerService.editPassword(passwordDto);
        return ResponseEntity.ok(HttpStatus.OK);
    }
}
