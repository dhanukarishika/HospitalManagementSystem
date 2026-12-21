package com.example.hms.config;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class JwtServiceTest {
    private final JwtService jwt = new JwtService("0123456789abcdef0123456789abcdef", 60000);
    @Test void tokenContainsEmailAndValidates() {
        String token=jwt.generateToken("demo@example.com");
        assertEquals("demo@example.com",jwt.extractUsername(token));
        assertTrue(jwt.isTokenValid(token,"demo@example.com"));
        assertFalse(jwt.isTokenValid(token,"someone@example.com"));
    }
    @Test void rejectsMalformedToken() { assertFalse(jwt.isTokenValid("not.a.jwt","demo@example.com")); }
}
