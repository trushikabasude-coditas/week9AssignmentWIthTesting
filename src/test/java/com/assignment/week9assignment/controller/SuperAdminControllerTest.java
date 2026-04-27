package com.assignment.week9assignment.controller;

import com.assignment.week9assignment.entity.Admin;
import com.assignment.week9assignment.service.SuperAdminService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SuperAdminControllerTest {
    @Mock
    private SuperAdminService service;
    @InjectMocks
    private SuperAdminController controller;
    private Admin admin;

    @BeforeEach
    void setup() {
        admin = new Admin();
    }

    @Test
    void testCreateAdmin() {
        when(service.createAdmin(admin))
                .thenReturn("Admin Created");

        String result = controller.createAdmin(admin);

        assertEquals("Admin Created", result);
        verify(service).createAdmin(admin);
    }

    @Test
    void testDeleteAdmin() {
        Long id = 1L;

        when(service.deleteAdmin(id))
                .thenReturn("Admin Deleted");

        String result = controller.deleteAdmin(id);
        assertEquals("Admin Deleted", result);
        verify(service).deleteAdmin(id);
    }
}