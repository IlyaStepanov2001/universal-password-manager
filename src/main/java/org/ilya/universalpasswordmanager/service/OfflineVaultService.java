package org.ilya.universalpasswordmanager.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.dto.SiteCredentialsDTO;
import org.ilya.universalpasswordmanager.entity.User;
import org.ilya.universalpasswordmanager.util.OfflineHtmlGenerator;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OfflineVaultService {

    private final PasswordManagerService passwordManagerService;
    private final EncryptionService encryptionService;
    private final OfflineHtmlGenerator htmlGenerator;

    public String generateOfflineHtml(String masterPassword) {
        User user = passwordManagerService.getCurrentUser();
        String salt = user.getSalt();

        List<SiteCredentialsDTO> entries = passwordManagerService.getPasswordsWithSites();

        String json = serializeToJson(entries);

        byte[] iv = encryptionService.generateIv();

        SecretKey key = encryptionService.deriveKey(masterPassword, salt.getBytes());
        byte[] ciphertext = encryptionService.encrypt(json.getBytes(StandardCharsets.UTF_8), key, iv);

        String checksum = encryptionService.sha256(json);

        String base64Ciphertext = Base64.getEncoder().encodeToString(ciphertext);
        String base64Iv = Base64.getEncoder().encodeToString(iv);

        return htmlGenerator.generate(base64Ciphertext, base64Iv, checksum, salt);
    }

    private String serializeToJson(List<SiteCredentialsDTO> entries) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            return mapper.writeValueAsString(entries);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Ошибка сериализации в JSON", e);
        }
    }
}
