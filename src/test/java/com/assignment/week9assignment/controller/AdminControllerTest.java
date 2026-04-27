package com.assignment.week9assignment.controller;
import com.assignment.week9assignment.entity.Candidate;
import com.assignment.week9assignment.entity.ClientAdmin;
import com.assignment.week9assignment.entity.Conference;
import com.assignment.week9assignment.controller.AdminControllerTest;

import com.assignment.week9assignment.service.AdminService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
    @ExtendWith(MockitoExtension.class)
     class AdminControllerTest {

            @Mock
            private AdminService adminService;

            @InjectMocks
            private AdminController adminController;

            private ClientAdmin clientAdmin;
            private Candidate candidate;
            private Conference conference;

            @BeforeEach
            void setup() {
                clientAdmin = new ClientAdmin();
                candidate = new Candidate();
                conference = new Conference();
            }
            @Test
            void testCreateClientAdmin() {
                when(adminService.createClientAdmin(clientAdmin))
                        .thenReturn("Client Admin Created");

                String response = adminController.createClientAdmin(clientAdmin);


                assertEquals("Client Admin Created", response);
                verify(adminService, times(1))
                        .createClientAdmin(clientAdmin);
            }

            @Test
            void testCreateCandidate() {
                when(adminService.createCandidate(candidate))
                        .thenReturn("Candidate Created");

                String response = adminController.createCandidate(candidate);

                assertEquals("Candidate Created", response);
                verify(adminService, times(1))
                        .createCandidate(candidate);
            }

            @Test
            void testCreateConference() {
                when(adminService.createConference(conference))
                        .thenReturn("Conference Created");

                String response = adminController.createConference(conference);

                assertEquals("Conference Created", response);
                verify(adminService, times(1))
                        .createConference(conference);
            }

            @Test
            void testDeleteConference() {
                Long id = 1L;

                when(adminService.deleteConference(id))
                        .thenReturn("Conference Deleted");

                String response = adminController.deleteConference(id);

                assertEquals("Conference Deleted", response);
                verify(adminService, times(1))
                        .deleteConference(id);

            }
        }