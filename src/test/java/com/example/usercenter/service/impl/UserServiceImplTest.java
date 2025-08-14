package com.example.usercenter.service.impl;

import com.example.usercenter.service.UserService;
import jakarta.annotation.Resource;
import lombok.extern.slf4j.Slf4j;
import org.apache.ibatis.annotations.Delete;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import static org.junit.jupiter.api.Assertions.*;

/**
 * @author DDD
 * @description 针对表【user】的数据库操作Service实现
 * @createDate 2025-07-21 14:52:44
 */
@Slf4j
@SpringBootTest
@ExtendWith(SpringExtension.class)
class UserServiceImplTest {
    @Autowired
    private UserService userService;
    // 测试用户注册
    @Test
    void testUserRegister_Success() {
        String userAccount = "newUser1234";
        String userPassword = "password123456";
        String checkPassword = "password123456";

        long userId = userService.userRegister(userAccount, userPassword, checkPassword);
        log.info("User ID: {}", userId);
        assertTrue(userId > 0);
    }

    // 测试用户注册失败（空账号）
    @Test
    void testUserRegister_EmptyAccount() {
        long userId = userService.userRegister("", "password123", "password123");
        assertEquals(-1, userId);
    }

    // 测试用户(空密码)
    @Test
    void testUserRegister_EmptyPassword() {
        long userId = userService.userRegister("testUser", "", "password123");
        assertEquals(-1, userId);
    }

    // 测试用户注册失败（空确认密码）
    @Test
    void testUserRegister_EmptyCheckPassword() {
        long userId = userService.userRegister("testUser", "password123", "");
        assertEquals(-1, userId);
    }

    // 测试用户注册失败（账号长度过短<4）
    @Test
    void testUserRegister_AccountTooShort() {
        long userId = userService.userRegister("abc", "password123", "password123");
        assertEquals(-1, userId);
    }

    // 测试用户注册失败（密码长度过短<8）
    @Test
    void testUserRegister_PasswordTooShort() {
        long userId = userService.userRegister("testUser", "pass", "pass");
        assertEquals(-1, userId);
    }

    // 测试用户注册失败（密码不一致）
    @Test
    void testUserRegister_PasswordMismatch() {
        long userId = userService.userRegister("testUser", "password123", "wrongpassword");
        assertEquals(-1, userId);
    }

    // 测试用户注册失败（账号已存在）
    @Test
    void testUserRegister_AccountExists() {
        // 假设已存在账号
        String userAccount = "existingUser";
        String userPassword = "password123456";
        String checkPassword = "password123456";

//

        // 第二次注册相同账号
        long userId2 = userService.userRegister(userAccount, userPassword, checkPassword);
        assertEquals(-1, userId2);
    }

    // 测试用户注册失败（账号包含特殊字符）
    @Test
    void testUserRegister_AccountWithSpecialChars() {
        long userId = userService.userRegister("test@user", "password123", "password123");
        assertEquals(-1, userId);
    }
}