package com.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginServiceTest {
    private final LoginService service = new LoginService();

    @Test
    void testValidLogin() {                                     // AC-1
        String token = service.login("admin", "password123");
        assertNotNull(token);
        assertTrue(token.startsWith("TOKEN-"));
    }

    @Test
    void testWrongPassword() {                                  // AC-2
        assertNull(service.login("admin", "wrongpass"));
    }

    @Test
    void testEmptyInputs() {                                    // AC-3
        assertNull(service.login("", "password123"));
        assertNull(service.login(null, null));
        assertNull(service.login("admin", ""));
    }

    @Test
    void testUserNotFound() {                                   // AC-4
        assertNull(service.login("unknown_user", "password123"));
    }
}
