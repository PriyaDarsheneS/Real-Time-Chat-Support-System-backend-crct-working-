package com.examly.springapp.service;

import com.examly.springapp.model.ChatMessage;
import com.examly.springapp.repository.ChatMessageRepository;
import com.examly.springapp.repository.ChatSessionRepository;
import jakarta.validation.ValidationException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatMessageService {

    @Autowired
    private ChatMessageRepository chatMessageRepository;

    @Autowired
    private ChatSessionRepository chatSessionRepository;

    public ChatMessage createMessage(ChatMessage message) {

        if(message.getSenderId()==null ||
           message.getSenderId().trim().isEmpty()) {

            throw new ValidationException(
                    "Sender ID must be provided");
        }

        if(message.getReceiverId()==null ||
           message.getReceiverId().trim().isEmpty()) {

            throw new ValidationException(
                    "Receiver ID must be provided");
        }

        if(message.getContent()==null ||
           message.getContent().trim().isEmpty() ||
           message.getContent().length()>500) {

            throw new ValidationException(
                    "Message content cannot be empty or exceed 500 characters");
        }

        if(!chatSessionRepository.existsById(
                message.getSessionId())) {

            throw new ValidationException(
                    "Session ID is invalid");
        }

        message.setTimestamp(LocalDateTime.now());
        message.setIsRead(false);

        return chatMessageRepository.save(message);
    }

    public List<ChatMessage> getMessagesBySessionId(
            Long sessionId) {

        return chatMessageRepository
                .findBySessionIdOrderByTimestampAsc(
                        sessionId);
    }

    public ChatMessage markAsRead(Long id) {

        ChatMessage message =
                chatMessageRepository
                        .findById(id)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "Message not Founded"));

        message.setIsRead(true);

        return chatMessageRepository.save(message);
    }
}