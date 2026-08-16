package com.examly.springapp.service;
import com.examly.springapp.dto.ChatMessageRequestDto;
import com.examly.springapp.dto.ChatMessageMapper;
import com.examly.springapp.exception.ResourceNotFoundException;
import com.examly.springapp.model.ChatMessage;
import com.examly.springapp.model.ChatSession;
import com.examly.springapp.repository.ChatMessageRepository;
import com.examly.springapp.repository.ChatSessionRepository;
import jakarta.validation.ValidationException;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChatMessageService {

    private final ChatMessageRepository chatMessageRepository;
    private final ChatSessionRepository chatSessionRepository;

    public ChatMessageService(ChatMessageRepository chatMessageRepository, ChatSessionRepository chatSessionRepository) {
        this.chatMessageRepository = chatMessageRepository;
        this.chatSessionRepository = chatSessionRepository;
    }

    public ChatMessage createMessage(ChatMessage message) {

    if (message.getSenderId() == null || message.getSenderId().trim().isEmpty()) {
        throw new ValidationException("Sender ID must be provided");
    }

    if (message.getReceiverId() == null || message.getReceiverId().trim().isEmpty()) {
        throw new ValidationException("Receiver ID must be provided");
    }

    if (message.getContent() == null || message.getContent().trim().isEmpty()
            || message.getContent().length() > 500) {
        throw new ValidationException("Message content cannot be empty or exceed 500 characters");
    }

    message.setTimestamp(LocalDateTime.now());
    message.setIsRead(false);

    return chatMessageRepository.save(message);
}

    public ChatMessage createMessageFromDto(ChatMessageRequestDto requestDto) {

    ChatMessage message = ChatMessageMapper.toEntity(requestDto);

    if (message == null) {
        throw new ValidationException("Message payload is required");
    }

    ChatSession session = chatSessionRepository.findById(requestDto.getSessionId())
            .orElseThrow(() -> new ValidationException("Session ID is invalid"));

    message.setChatSession(session);

    return createMessage(message);
}

    public List<ChatMessage> getMessagesBySessionId(Long sessionId) {
        return chatMessageRepository.findByChatSessionSessionIdOrderByTimestampAsc(sessionId);
    }

    public List<ChatMessage> getMessagesBySessionIdAsEntities(Long sessionId) {
        return getMessagesBySessionId(sessionId);
    }

    public ChatMessage markAsRead(Long id) {
        ChatMessage message = chatMessageRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Message not found"));
        message.setIsRead(true);
        return chatMessageRepository.save(message);
    }
}
