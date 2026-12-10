package com.demo;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class LoginService {
    private static final String VALID_USER = "admin";
    private static final String VALID_PASS = "password123";
    private static final int MAX_FAIL_TIMES = 5;

    /** 模拟数据库：用户名 -> 连续失败次数（V1.1 变更新增） */
    private static final Map<String, Integer> FAIL_COUNTER = new ConcurrentHashMap<>();

    public synchronized String login(String username, String password) {
        if (username == null || username.isEmpty()
                || password == null || password.isEmpty()) {
            return null;                                        // 对应 AC-3
        }
        if (failCountOf(username) >= MAX_FAIL_TIMES) {
            return null;                                        // 对应 AC-5：已锁定
        }
        if (VALID_USER.equals(username) && VALID_PASS.equals(password)) {
            FAIL_COUNTER.remove(username);                      // 对应 AC-6：成功即清零
            return "TOKEN-" + System.currentTimeMillis();        // 对应 AC-1
        }
        FAIL_COUNTER.merge(username, 1, Integer::sum);           // 对应 AC-5：累计失败
        return null;                                            // 对应 AC-2 / AC-4
    }

    private int failCountOf(String username) {
        return FAIL_COUNTER.getOrDefault(username, 0);
    }

    /** 仅用于单元测试隔离，业务代码不调用 */
    static void resetFailCounter() {
        FAIL_COUNTER.clear();
    }
}
