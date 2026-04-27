package com.assignment.week9assignment.service;
import com.assignment.week9assignment.dto.LoginDto;
import com.assignment.week9assignment.utils.JwtUtil;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginServiceTest {

    @Mock
    private AuthenticationManager authenticationManager;
    @Mock
    private JwtUtil jwtUtil;
    @Mock
    private Authentication authentication;

    @InjectMocks
    private LoginService loginService;

    private LoginDto loginDto;

    @BeforeEach
    void setup() {
        loginDto = new LoginDto("user", "pass");
        SecurityContextHolder.clearContext();
    }

    @Test
    void testLoginSuccess() {
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);
        when(jwtUtil.generateToken(authentication)).thenReturn("jwt-token");
        String result = loginService.login(loginDto);
        assertEquals("jwt-token", result);
        assertEquals(authentication, SecurityContextHolder.getContext().getAuthentication());

        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(jwtUtil).generateToken(authentication);
    }

//    @Test
//    void testLoginAuthenticationFailure() {
//        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
//                .thenThrow(new RuntimeException("Bad credentials"));
//        assertThrows(RuntimeException.class, () -> loginService.login(loginDto));
//        verify(authenticationManager).authenticate(any(UsernamePasswordAuthenticationToken.class));
//        verify(jwtUtil, never()).generateToken(any());
//    }
}