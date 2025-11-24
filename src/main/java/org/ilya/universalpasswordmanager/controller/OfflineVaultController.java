package org.ilya.universalpasswordmanager.controller;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.dto.MasterPasswordRequest;
import org.ilya.universalpasswordmanager.service.OfflineVaultService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/universal-password-manager/offline-vault")
public class OfflineVaultController {

    private final OfflineVaultService offlineVaultService;

    @PostMapping
    public ResponseEntity<String> exportVault(@RequestBody MasterPasswordRequest request) {
        String html = offlineVaultService.generateOfflineHtml(request.getPassword());
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"vault.html\"")
                .contentType(MediaType.TEXT_HTML)
                .body(html);
    }
}
