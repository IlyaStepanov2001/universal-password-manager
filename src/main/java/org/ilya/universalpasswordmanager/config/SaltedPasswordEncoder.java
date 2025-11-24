package org.ilya.universalpasswordmanager.config;

import org.ilya.universalpasswordmanager.util.KeyGenerator;
import org.springframework.security.crypto.password.PasswordEncoder;

public class SaltedPasswordEncoder implements PasswordEncoder {

    @Override
    public String encode(CharSequence rawPassword) {
        throw new UnsupportedOperationException("Используйте метод encodeWithSalt");
    }

    @Override
    public boolean matches(CharSequence rawPassword, String encodedPassword) {
        throw new UnsupportedOperationException("Используйте метод matchesWithSalt ");
    }

    public String encodeWithSalt(CharSequence rawPassword, String salt) {
        return KeyGenerator.getKey(rawPassword.toString(), salt);
    }

    public boolean matchesWithSalt(CharSequence rawPassword, String encodedPassword, String salt) {
        String newHash = encodeWithSalt(rawPassword, salt);
        return newHash.equals(encodedPassword);
    }
}
