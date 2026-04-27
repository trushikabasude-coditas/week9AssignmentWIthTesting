package com.assignment.week9assignment.controller;

import static org.junit.jupiter.api.Assertions.*;


import com.assignment.week9assignment.entity.Session;
import com.assignment.week9assignment.service.SessionService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

    @ExtendWith(MockitoExtension.class)
    class ClientAdminControllerTest {

        @Mock
        private SessionService sessionService;

        @InjectMocks
        private ClientAdminController clientAdminController;

        private Session session;

        @BeforeEach
        void setup() {
            session = new Session();
        }

        @Test
        void testAddSession() {
            Long conferenceId = 1L;

            when(sessionService.addSession(session, conferenceId))
                    .thenReturn("Session Added");

            String result = clientAdminController.addSession(session, conferenceId);

            assertEquals("Session Added", result);
            verify(sessionService).addSession(session, conferenceId);
        }
    }

