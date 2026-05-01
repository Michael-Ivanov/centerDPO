package org.example.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PasswordUtilTest {

    @Test
    void testHashSHA256() {
        String password = "password123";
        String hash = PasswordUtil.hashSHA256(password);

        assertNotNull(hash);
        assertTrue(hash.length() > 0);
    }

    @Test
    void testHashConsistency() {
        String password = "testPass";
        String hash1 = PasswordUtil.hashSHA256(password);
        String hash2 = PasswordUtil.hashSHA256(password);

        assertEquals(hash1, hash2);
    }

    @Test
    void testDifferentPasswordsDifferentHashes() {
        String hash1 = PasswordUtil.hashSHA256("password1");
        String hash2 = PasswordUtil.hashSHA256("password2");

        assertNotEquals(hash1, hash2);
    }

    @Test
    void testVerifyPasswordCorrect() {
        String rawPassword = "admin";
        String hashedPassword = PasswordUtil.hashSHA256(rawPassword);

        assertTrue(PasswordUtil.verifyPassword(rawPassword, hashedPassword));
    }

    @Test
    void testVerifyPasswordIncorrect() {
        String rawPassword = "admin";
        String wrongPassword = "user";
        String hashedPassword = PasswordUtil.hashSHA256(rawPassword);

        assertFalse(PasswordUtil.verifyPassword(wrongPassword, hashedPassword));
    }

    @Test
    void testVerifyKnownPassword() {
        String rawPassword = "admin";
        String correctHash = "8c6976e5b5410415bde908bd4dee15dfb167a9c873fc4bb8a81f6f2ab448a918";
        String computedHash = PasswordUtil.hashSHA256(rawPassword);

        assertEquals(correctHash, computedHash);
    }
}