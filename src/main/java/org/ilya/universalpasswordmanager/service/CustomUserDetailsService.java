package org.ilya.universalpasswordmanager.service;

import org.ilya.universalpasswordmanager.config.CustomUserDetails;
import org.ilya.universalpasswordmanager.entity.User;
import org.ilya.universalpasswordmanager.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException("Пользователь не найден (CustomUserDetailsService))"));
        return new CustomUserDetails(user);
    }
}
