package com.assessment.employee.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.*;

class JwtServiceTest {

    private final JwtService jwtService = new JwtService();

    @BeforeEach
    void setup() {
        ReflectionTestUtils.setField(jwtService, "secret", "change-this-development-secret-key-change-this-development-secret-key");
        ReflectionTestUtils.setField(jwtService, "expirationMs", 3600000L);
    }

    @Test
    void generateToken_isValidAndExtractsEmail() {
        String token = jwtService.generateToken("admin@gmail.com", "ADMIN", 1L);
        assertNotNull(token);
        assertTrue(jwtService.isValid(token));
        assertEquals("admin@gmail.com", jwtService.extractEmail(token));
    }

    @Test
    void isValid_rejectsInvalidToken() {
        assertFalse(jwtService.isValid("invalid.token.value"));
        assertFalse(jwtService.isValid(""));
    }
}
