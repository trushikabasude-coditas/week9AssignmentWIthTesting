package com.assignment.week9assignment.controller;

import static org.junit.jupiter.api.Assertions.*;


import com.assignment.week9assignment.dto.LoginDto;
import com.assignment.week9assignment.service.LoginService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginControllerTest {

    @Mock
    private LoginService loginService;

    @InjectMocks
    private LoginController loginController;

    private LoginDto loginDto;

    @BeforeEach
    void setup() {
        loginDto = new LoginDto("testUser", "password@123");
    }

    @Test
    void testLoginSuccess() {
        when(loginService.login(loginDto))
                .thenReturn("Login Successful");

        String result = loginController.login(loginDto);

        assertEquals("Login Successful", result);
        verify(loginService).login(loginDto);
    }
}