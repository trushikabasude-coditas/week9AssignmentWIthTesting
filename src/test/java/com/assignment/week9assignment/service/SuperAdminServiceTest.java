package com.assignment.week9assignment.service;

import com.assignment.week9assignment.entity.Admin;
import com.assignment.week9assignment.entity.User;
import com.assignment.week9assignment.enums.Role;
import com.assignment.week9assignment.repository.AdminRepo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SuperAdminServiceTest {

    @Mock
    private AdminRepo adminRepo;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private SuperAdminService service;

    private Admin admin;
    private User user;

    @BeforeEach
    void setup() {
        user = new User();
        user.setPassword("plain");

        admin = new Admin();
        admin.setUser(user);
    }

    @Test
    void testCreateAdmin() {
        when(passwordEncoder.encode("plain")).thenReturn("encoded");

        String result = service.createAdmin(admin);

        assertEquals(Role.ADMIN, admin.getUser().getRole());
        assertEquals("encoded", admin.getUser().getPassword());
        verify(adminRepo).save(admin);
        assertEquals("User saved successfully", result);
    }

    @Test
    void testDeleteAdmin() {
        Long id = 1L;

        when(adminRepo.findById(id)).thenReturn(Optional.of(admin));

        String result = service.deleteAdmin(id);

        verify(adminRepo).delete(admin);
        assertEquals("Admin deleted Successfully", result);
    }

    @Test
    void testDeleteAdmin_Exception() {
        Long id = 1L;

        when(adminRepo.findById(id)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> service.deleteAdmin(id));

        verify(adminRepo, never()).delete(any());
    }
}