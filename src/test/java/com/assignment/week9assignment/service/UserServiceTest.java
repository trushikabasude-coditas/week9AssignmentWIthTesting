package com.assignment.week9assignment.service;

import com.assignment.week9assignment.entity.User;
import com.assignment.week9assignment.repository.UserRepository;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    private User user;

    @BeforeEach
    void setup() {
        user = new User();
        user.setUsername("testUser");
    }

    @Test
    void testLoadUserByUsername_Success() {
        when(userRepository.findByUsername("testUser"))
                .thenReturn(Optional.of(user));

        User result = userService.loadUserByUsername("testUser");

        assertEquals("testUser", result.getUsername());
        verify(userRepository).findByUsername("testUser");
    }

    @Test
    void testLoadUserByUsername_Exception() {
        when(userRepository.findByUsername("testUser"))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> userService.loadUserByUsername("testUser"));

        verify(userRepository).findByUsername("testUser");
    }
}
