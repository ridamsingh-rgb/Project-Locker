package connection;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.security.MessageDigest;
import java.util.Base64;

public class PasswordUtil {

    private static final int ITERATIONS = 65536;
    private static final int KEY_LENGTH = 256;
    private static final int SALT_LENGTH = 16;

    // Generate secure random salt
    private static byte[] generateSalt() {

        byte[] salt = new byte[SALT_LENGTH];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        return salt;
    }

    // Hash password
    public static String hashPassword(String password) {

        try {

            byte[] salt = generateSalt();

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    ITERATIONS,
                    KEY_LENGTH
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] hash = factory.generateSecret(spec).getEncoded();

            spec.clearPassword();

            String encodedSalt =
                    Base64.getEncoder().encodeToString(salt);

            String encodedHash =
                    Base64.getEncoder().encodeToString(hash);

            return encodedSalt + ":" + encodedHash;

        } catch (Exception e) {

            throw new RuntimeException(
                    "Password hashing failed!",
                    e
            );
        }
    }

    // Verify password
    public static boolean verifyPassword(
            String password,
            String storedPassword
    ) {

        try {

            String[] parts = storedPassword.split(":");

            if (parts.length != 2) {
                return false;
            }

            byte[] salt =
                    Base64.getDecoder().decode(parts[0]);

            byte[] storedHash =
                    Base64.getDecoder().decode(parts[1]);

            PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(),
                    salt,
                    ITERATIONS,
                    KEY_LENGTH
            );

            SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

            byte[] enteredHash =
                    factory.generateSecret(spec).getEncoded();

            spec.clearPassword();

            return MessageDigest.isEqual(
                    storedHash,
                    enteredHash
            );

        } catch (Exception e) {

            return false;
        }
    }
}