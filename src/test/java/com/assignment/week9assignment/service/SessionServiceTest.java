package com.assignment.week9assignment.service;

import com.assignment.week9assignment.entity.Conference;
import com.assignment.week9assignment.entity.Session;
import com.assignment.week9assignment.repository.ConferenceRepo;
import com.assignment.week9assignment.repository.SessionRepo;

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
class SessionServiceTest {

    @Mock
    private SessionRepo sessionRepo;

    @Mock
    private ConferenceRepo conferenceRepo;

    @InjectMocks
    private SessionService sessionService;

    private Session session;
    private Conference conference;

    @BeforeEach
    void setup() {
        session = new Session();
        conference = new Conference();
    }

    @Test
    void testAddSession() {
        Long conferenceId = 1L;

        when(conferenceRepo.findById(conferenceId))
                .thenReturn(Optional.of(conference));

        String result = sessionService.addSession(session, conferenceId);

        assertEquals(conference, session.getConference());
        verify(sessionRepo).save(session);
        assertEquals("session add to the conference successfully", result);
    }

    @Test
    void testAddSession_Exception() {
        Long conferenceId = 1L;

        when(conferenceRepo.findById(conferenceId))
                .thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> sessionService.addSession(session, conferenceId));

        verify(sessionRepo, never()).save(any());
    }
}