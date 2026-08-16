package com.examly.springapp.controller;

import com.examly.springapp.dto.ChatMessageMapper;
import com.examly.springapp.dto.ChatMessageRequestDto;
import com.examly.springapp.dto.ChatMessageResponseDto;
import com.examly.springapp.model.ChatMessage;
import com.examly.springapp.service.ChatMessageService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/messages")
public class ChatMessageController {

    @Autowired
    private ChatMessageService chatMessageService;

    @PostMapping
    public ResponseEntity<?> createMessage(@Valid @RequestBody ChatMessageRequestDto requestDto) {
        ChatMessage saved = chatMessageService.createMessageFromDto(requestDto);
        return ResponseEntity.status(201).body(ChatMessageMapper.toResponseDto(saved));
    }

    @GetMapping("/{sessionId}")
    public ResponseEntity<?> getMessagesBySessionId(@PathVariable Long sessionId) {
        List<ChatMessage> messages = chatMessageService.getMessagesBySessionId(sessionId);
        if (messages.isEmpty()) {
            Map<String, String> map = new HashMap<>();
            map.put("message", "Session not found");
            return ResponseEntity.status(404).body(map);
        }
        List<ChatMessageResponseDto> response = messages.stream()
                .map(ChatMessageMapper::toResponseDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long id) {
        ChatMessage updated = chatMessageService.markAsRead(id);
        return ResponseEntity.ok(ChatMessageMapper.toResponseDto(updated));
    }
}
