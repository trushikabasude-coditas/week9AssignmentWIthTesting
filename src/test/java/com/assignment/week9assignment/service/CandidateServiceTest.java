package com.assignment.week9assignment.service;

import com.assignment.week9assignment.entity.Candidate;
import com.assignment.week9assignment.entity.Conference;
import com.assignment.week9assignment.entity.Session;
import com.assignment.week9assignment.repository.CandidateRepo;
import com.assignment.week9assignment.repository.ConferenceRepo;
import com.assignment.week9assignment.repository.SessionRepo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CandidateServiceTest {

    @Mock
    private ConferenceRepo conferenceRepo;

    @Mock
    private SessionRepo sessionRepo;

    @Mock
    private CandidateRepo candidateRepo;

    @InjectMocks
    private CandidateService service;

    private Candidate candidate;
    private Session session;
    private Conference conference;

    @BeforeEach
    void setup() {
        candidate = new Candidate();
        session = new Session();
        conference = new Conference();
    }

    @Test
    void testGetAllConference() {
        List<Conference> list = new ArrayList<>();
        list.add(conference);

        when(conferenceRepo.findAll()).thenReturn(list);

        List<Conference> result = service.getAllConference();

        assertEquals(1, result.size());
        verify(conferenceRepo).findAll();
    }

    @Test
    void testEnrollSession() {
        Long candidateId = 1L;
        Long sessionId = 2L;

        when(candidateRepo.findById(candidateId)).thenReturn(Optional.of(candidate));
        when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));

        String result = service.enrollSession(candidateId, sessionId);

        assertEquals(1, candidate.getSessionList().size());
        assertEquals(1, session.getCandidateList().size());

        verify(candidateRepo).save(candidate);
        verify(sessionRepo).save(session);

        assertEquals("enrolled to the session successfully", result);
    }

    @Test
    void testEnrollSession_Exception() {
        when(candidateRepo.findById(1L)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class,
                () -> service.enrollSession(1L, 2L));

        verify(candidateRepo, never()).save(any());
    }

    @Test
    void testShowQR_FirstAttendance() {
        Long sessionId = 1L;

        when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));

        String result = service.showQR("\"QR:123\"", sessionId);

        assertEquals(1L, session.getAttendance());
        assertEquals("attendance added", result);
    }

    @Test
    void testShowQR_IncrementAttendance() {
        Long sessionId = 1L;
        session.setAttendance(2L);

        when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));

        String result = service.showQR("\"QR:123\"", sessionId);

        assertEquals(3L, session.getAttendance());
        assertEquals("attendance added", result);
    }

    @Test
    void testShowQR_InvalidQR() {
        Long sessionId = 1L;

        when(sessionRepo.findById(sessionId)).thenReturn(Optional.of(session));

        assertThrows(RuntimeException.class,
                () -> service.showQR("INVALID", sessionId));
    }
}