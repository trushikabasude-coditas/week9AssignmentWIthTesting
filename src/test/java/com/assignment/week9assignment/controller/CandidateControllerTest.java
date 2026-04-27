package com.assignment.week9assignment.controller;

import static org.junit.jupiter.api.Assertions.*;

import com.assignment.week9assignment.entity.Conference;
import com.assignment.week9assignment.service.CandidateService;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.Arrays;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CandidateControllerTest {

    @Mock
    private CandidateService candidateService;

    @InjectMocks
    private CandidateController candidateController;

    private Conference conference;

    @BeforeEach
    void setup() {
        conference = new Conference();
    }

    @Test
    void testGetAllConference() {
        List<Conference> mockList = Arrays.asList(conference);

        when(candidateService.getAllConference())
                .thenReturn(mockList);

        List<Conference> result = candidateController.getAllConference();

        assertEquals(1, result.size());
        verify(candidateService, times(1)).getAllConference();
    }

    @Test
    void testEnrollSession() {
        Long candidateId = 1L;
        Long sessionId = 10L;

        when(candidateService.enrollSession(candidateId, sessionId))
                .thenReturn("Enrolled Successfully");

        String result = candidateController.enrollSession(candidateId, sessionId);

        assertEquals("Enrolled Successfully", result);
        verify(candidateService).enrollSession(candidateId, sessionId);
    }

    @Test
    void testShowQR() {
        String qr = "sampleQR";
        Long sessionId = 5L;

        when(candidateService.showQR(qr, sessionId))
                .thenReturn("QR Valid");

        String result = candidateController.showQR(qr, sessionId);

        assertEquals("QR Valid", result);
        verify(candidateService).showQR(qr, sessionId);
    }
}