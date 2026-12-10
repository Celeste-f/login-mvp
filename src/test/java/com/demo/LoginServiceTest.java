package com.demo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class LoginServiceTest {
    private final LoginService service = new LoginService();

    @BeforeEach
    void setUp() {
        LoginService.resetFailCounter();                        // 隔离 V1.1 静态计数器
    }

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

    @Test
    void testLockedAfterFiveFailures() {                        // AC-5 防爆破
        for (int i = 0; i < 5; i++) {
            assertNull(service.login("admin", "wrongpass"), "第 " + (i + 1) + " 次失败应返回 null");
        }
        assertNull(service.login("admin", "password123"), "锁定后正确密码也必须返回 null");
    }

    @Test
    void testSuccessResetsFailCounter() {                       // AC-6 计数复位
        for (int i = 0; i < 4; i++) {
            assertNull(service.login("admin", "wrongpass"));
        }
        assertNotNull(service.login("admin", "password123"), "第 5 次前成功应放行");
        for (int i = 0; i < 4; i++) {
            assertNull(service.login("admin", "wrongpass"));
        }
        assertNotNull(service.login("admin", "password123"), "计数已清零，不应被误锁");
    }
}
