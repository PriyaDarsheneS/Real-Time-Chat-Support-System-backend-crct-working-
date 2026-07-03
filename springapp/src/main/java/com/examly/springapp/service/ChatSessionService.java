package com.examly.springapp.service;

import com.examly.springapp.model.ChatSession;
import com.examly.springapp.repository.ChatSessionRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ChatSessionService {

    @Autowired
    private ChatSessionRepository repository;

    public ChatSession createSession(ChatSession session) {

        if(session.getCustomerId()==null ||
           session.getCustomerId().trim().isEmpty()) {
            throw new ValidationException(
                    "Customer ID must be provided");
        }

        if(session.getAgentId()==null ||
           session.getAgentId().trim().isEmpty()) {
            throw new ValidationException(
                    "Agent ID must be provided");
        }

        session.setStartTime(LocalDateTime.now());
        session.setStatus("ACTIVE");

        return repository.save(session);
    }

    public Optional<ChatSession> getSessionById(Long id) {

        return repository.findById(id);
    }

    public ChatSession closeSession(Long id) {

        ChatSession session =
                repository.findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Session not found"));

        session.setEndTime(LocalDateTime.now());
        session.setStatus("CLOSED");

        return repository.save(session);
    }
}