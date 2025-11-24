package org.ilya.universalpasswordmanager.service;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.config.SaltedPasswordEncoder;
import org.ilya.universalpasswordmanager.dto.UserDTO;
import org.ilya.universalpasswordmanager.entity.User;
import org.ilya.universalpasswordmanager.repository.UserRepository;
import org.ilya.universalpasswordmanager.util.SaltGenerator;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final SaltedPasswordEncoder saltedPasswordEncoder;

    public User save(UserDTO userDTO) {
        if (userRepository.findByUsername(userDTO.getUsername()).isPresent()) {
            throw new RuntimeException("Пользователь " + userDTO.getUsername() + " уже зарегистрирован.");
        }
        if (userRepository.findByEmail(userDTO.getEmail()).isPresent()) {
            throw new RuntimeException("Эл. почта " + userDTO.getEmail() + " уже используется.");
        }

        User user = new User();
        user.setSalt(SaltGenerator.generateSalt());
        user.setUsername(userDTO.getUsername());
        user.setPassword(saltedPasswordEncoder.encodeWithSalt(userDTO.getPassword(), user.getSalt()));
        user.setEmail(userDTO.getEmail());
        return userRepository.save(user);
    }
}
