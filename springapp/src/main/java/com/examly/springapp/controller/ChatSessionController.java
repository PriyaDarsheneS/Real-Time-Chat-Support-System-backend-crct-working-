package com.examly.springapp.controller;

import com.examly.springapp.model.ChatSession;
import com.examly.springapp.service.ChatSessionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/sessions")
public class ChatSessionController {

    @Autowired
    private ChatSessionService chatSessionService;

    @PostMapping
    public ResponseEntity<?> createSession(
            @RequestBody ChatSession session) {

        try {

            return ResponseEntity
                    .status(201)
                    .body(chatSessionService
                            .createSession(session));

        } catch(Exception e) {

            Map<String,String> map =
                    new HashMap<>();

            map.put("message",
                    e.getMessage());

            return ResponseEntity
                    .badRequest()
                    .body(map);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getSessionById(
            @PathVariable Long id) {

        Optional<ChatSession> session =
                chatSessionService
                        .getSessionById(id);

        if(session.isEmpty()) {

            Map<String,String> map =
                    new HashMap<>();

            map.put("message",
                    "Session not found");

            return ResponseEntity
                    .status(404)
                    .body(map);
        }

        return ResponseEntity
                .ok(session.get());
    }

    @PutMapping("/{id}/close")
    public ResponseEntity<?> closeSession(
            @PathVariable Long id) {

        try {

            return ResponseEntity
                    .ok(chatSessionService
                            .closeSession(id));

        } catch(Exception e) {

            Map<String,String> map =
                    new HashMap<>();

            map.put("message",
                    "Session not found");

            return ResponseEntity
                    .status(404)
                    .body(map);
        }
    }
}