package org.ilya.universalpasswordmanager.service;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.config.CustomUserDetails;
import org.ilya.universalpasswordmanager.dto.PasswordDto;
import org.ilya.universalpasswordmanager.dto.SiteCredentialsDTO;
import org.ilya.universalpasswordmanager.dto.SiteDto;
import org.ilya.universalpasswordmanager.entity.Password;
import org.ilya.universalpasswordmanager.entity.Site;
import org.ilya.universalpasswordmanager.entity.User;
import org.ilya.universalpasswordmanager.repository.PasswordRepository;
import org.ilya.universalpasswordmanager.repository.SiteRepository;
import org.ilya.universalpasswordmanager.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PasswordManagerService {

    private final SiteRepository siteRepository;
    private final PasswordRepository passwordRepository;
    private final UserRepository userRepository;
    private final EncryptionService encryptionService;

    private Site addSite(String url, User user) {
        Site site = new Site();
        site.setUrl(url);
        site.setUser(user);
        return siteRepository.save(site);
    }

    public SiteDto addCredential(SiteCredentialsDTO credentialDto) {
        User user = getCurrentUser();
        Site site = siteRepository.findByUrlAndUserId(credentialDto.getUrl(), user.getId())
                .orElseGet(() -> addSite(credentialDto.getUrl(), user));

        String masterKey = ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getPassword();

        Password password = new Password();
        password.setSite(site);
        password.setEncryptedLogin(encryptionService.encrypt(credentialDto.getLogin(), masterKey));
        password.setEncryptedPassword(encryptionService.encrypt(credentialDto.getPassword(), masterKey));
        password.setNote(credentialDto.getNote());
        passwordRepository.save(password);
        return new SiteDto(site.getId(), site.getUrl());
    }

    public List<SiteDto> getSites() {
        List<Site> sites = siteRepository.findByUser(getCurrentUser());
        return sites.stream()
                .map(site -> new SiteDto(
                        site.getId(),
                        site.getUrl()
                ))
                .toList();
    }

    public List<PasswordDto> getPasswords(String url) {
        List<Password> passwords = passwordRepository.findBySite(siteRepository.findByUrlAndUserId(url, getCurrentUser().getId()).orElseThrow(() -> new RuntimeException("Сайт не найден")));
        String masterKey = ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getPassword();
        System.out.println(masterKey);
        return passwords.stream()
                .map(password -> new PasswordDto(
                        password.getId(),
                        encryptionService.decrypt(password.getEncryptedLogin(), masterKey),
                        encryptionService.decrypt(password.getEncryptedPassword(), masterKey),
                        password.getNote()
                ))
                .toList();
    }

    public List<SiteCredentialsDTO> getPasswordsWithSites() {
        List<SiteCredentialsDTO> result = new ArrayList<>();
        String masterKey = ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getPassword();

        List<Site> sites = siteRepository.findAll();
        for (Site site : sites) {
            List<Password> passwords = passwordRepository.findBySite(site);
            for (Password password : passwords) {
                SiteCredentialsDTO dto = new SiteCredentialsDTO(
                        site.getUrl(),
                        encryptionService.decrypt(password.getEncryptedLogin(), masterKey),
                        encryptionService.decrypt(password.getEncryptedPassword(), masterKey),
                        password.getNote()
                );
                result.add(dto);
            }
        }
        return result;
    }

    public void deletePassword(Long passwordId) {
        Password password = passwordRepository.findById(passwordId).orElseThrow(() -> new RuntimeException("Пароль не найден"));
        Long siteId = password.getSite().getId();
        passwordRepository.delete(password);
        if (passwordRepository.countBySiteId(siteId) == 0) {
            siteRepository.deleteById(siteId);
        }
    }

    public void editPassword(PasswordDto passwordDto) {
        Password password = passwordRepository.findById(passwordDto.getId()).orElseThrow(() -> new RuntimeException("Пароль не найден"));

        String masterKey = ((CustomUserDetails) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getPassword();
        password.setEncryptedLogin(encryptionService.encrypt(passwordDto.getLogin(), masterKey));
        password.setEncryptedPassword(encryptionService.encrypt(passwordDto.getPassword(), masterKey));
        password.setNote(passwordDto.getNote());

        passwordRepository.save(password);
    }

    public User getCurrentUser() {
        return userRepository.findByUsername(
                SecurityContextHolder.getContext().getAuthentication().getName()).orElseThrow(
                () -> new RuntimeException("Пользователь не найден"));
    }
}
