package com.assignment.week9assignment.service;
import com.assignment.week9assignment.entity.Candidate;
import com.assignment.week9assignment.entity.ClientAdmin;
import com.assignment.week9assignment.entity.Conference;
import com.assignment.week9assignment.entity.Session;
import com.assignment.week9assignment.entity.User;
import com.assignment.week9assignment.enums.Role;
import com.assignment.week9assignment.repository.CandidateRepo;
import com.assignment.week9assignment.repository.ClientAdminRepo;
import com.assignment.week9assignment.repository.ConferenceRepo;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.List;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

    @ExtendWith(MockitoExtension.class)
    class AdminServiceTest {
        @Mock
        private ClientAdminRepo clientAdminRepo;

        @Mock
        private CandidateRepo candidateRepo;

        @Mock
        private ConferenceRepo conferenceRepo;

        @Mock
        private PasswordEncoder passwordEncoder;

        @InjectMocks
        private AdminService service;

        private ClientAdmin clientAdmin;
        private Candidate candidate;
        private Conference conference;
        private Session session;
        private User user;

        @BeforeEach
        void setup() {
            user = new User();
            user.setPassword("plain");

            clientAdmin = new ClientAdmin();
            clientAdmin.setUser(user);

            candidate = new Candidate();
            candidate.setUser(user);

            session = new Session();

            conference = new Conference();
            List<Session> sessions = new ArrayList<>();
            sessions.add(session);
            conference.setSessions(sessions);
        }

        @Test
        void testCreateClientAdmin() {
            when(passwordEncoder.encode("plain")).thenReturn("encoded");

            String result = service.createClientAdmin(clientAdmin);

            assertEquals(Role.CLIENT_ADMIN, clientAdmin.getUser().getRole());
            assertEquals("encoded", clientAdmin.getUser().getPassword());
            verify(clientAdminRepo).save(clientAdmin);
            assertEquals("Client Admin created Successfully", result);
        }

        @Test
        void testCreateCandidate() {
            when(passwordEncoder.encode("plain")).thenReturn("encoded");

            String result = service.createCandidate(candidate);

            assertEquals(Role.CANDIDATE, candidate.getUser().getRole());
            assertEquals("encoded", candidate.getUser().getPassword());
            verify(candidateRepo).save(candidate);
            assertEquals("candidate is created successfully", result);
        }

        @Test
        void testCreateConference() {
            String result = service.createConference(conference);

            assertEquals(conference, conference.getSessions().get(0).getConference());
            verify(conferenceRepo).save(conference);
            assertEquals("conference is created!!", result);
        }

        @Test
        void testDeleteConference() {
            Long id = 1L;

            when(conferenceRepo.findById(id)).thenReturn(Optional.of(conference));

            String result = service.deleteConference(id);

            assertNull(conference.getSessions().get(0).getConference());
            verify(conferenceRepo).delete(conference);
            assertEquals("hey conference deleted!!", result);
        }
        @Test
        void testDeleteConference_Exception() {
            Long id = 1L;

            when(conferenceRepo.findById(id)).thenReturn(Optional.empty());

            assertThrows(RuntimeException.class, () -> service.deleteConference(id));

            verify(conferenceRepo, never()).delete(any());
        }
    }