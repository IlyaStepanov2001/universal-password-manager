package org.ilya.universalpasswordmanager.service;

import lombok.RequiredArgsConstructor;
import org.ilya.universalpasswordmanager.dto.UserDTO;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final UserService userService;

    public void register(UserDTO userDTO) {
        userService.save(userDTO);
    }
}
