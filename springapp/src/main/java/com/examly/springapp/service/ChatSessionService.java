package com.examly.springapp.service;

import com.examly.springapp.dto.ChatSessionRequestDto;
import com.examly.springapp.dto.ChatSessionMapper;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.ChatSession;
import com.examly.springapp.repository.ChatSessionRepository;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Service;
import com.examly.springapp.model.User;
import com.examly.springapp.repository.UserRepository;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class ChatSessionService {

    private final ChatSessionRepository repository;
    private final UserRepository userRepository;

    public ChatSessionService(ChatSessionRepository repository, UserRepository userRepository) {
        this.repository = repository;
        this.userRepository = userRepository;
    }

    public ChatSession createSession(ChatSession session) {
        if (session.getCustomerId() == null || session.getCustomerId().trim().isEmpty()) {
            throw new ValidationException("Customer ID must be provided");
        }
        if (session.getAgentId() == null || session.getAgentId().trim().isEmpty()) {
            throw new ValidationException("Agent ID must be provided");
        }
        session.setStartTime(LocalDateTime.now());
        session.setStatus("ACTIVE");
        return repository.save(session);
    }

    public ChatSession createSessionFromDto(ChatSessionRequestDto requestDto) {

    ChatSession session = ChatSessionMapper.toEntity(requestDto);

    if (session == null) {
        throw new ValidationException("Session payload is required");
    }

    User user = userRepository.findById(requestDto.getUserId())
            .orElseThrow(() -> new ResourceNotFoundException("User not found"));

    session.setUser(user);

    return createSession(session);
}
    public Optional<ChatSession> getSessionById(Long id) {
        return repository.findById(id);
    }

    public ChatSession closeSession(Long id) {
        ChatSession session = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Session not found"));
        session.setEndTime(LocalDateTime.now());
        session.setStatus("CLOSED");
        return repository.save(session);
    }
}
