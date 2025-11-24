package org.ilya.universalpasswordmanager.util;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

public class KeyGenerator {
    public static String getKey(String masterPassword, String salt)  {
        PBEKeySpec spec = new PBEKeySpec(masterPassword.toCharArray(), salt.getBytes(), 100000, 256);
        return generateKey(spec);
    }

    private static String generateKey(PBEKeySpec spec) {
        byte[] key;
        try {
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            key = skf.generateSecret(spec).getEncoded();
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new RuntimeException("Password hashing failed", e);
        }
        return Base64.getEncoder().encodeToString(key);
    }
}
