package com.examly.springapp.controller;

import com.examly.springapp.model.ChatMessage;
import com.examly.springapp.service.ChatMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
public class ChatMessageController {

 @Autowired
 private ChatMessageService chatMessageService;

 @PostMapping
 public ResponseEntity<?> createMessage(
 @RequestBody ChatMessage message) {

 try {

 return ResponseEntity
 .status(201)
 .body(
 chatMessageService
 .createMessage(message)
 );

 } catch(Exception e) {

 Map<String,String> map =
 new HashMap<>();

 map.put(
 "message",
 e.getMessage()
 );

 return ResponseEntity
 .badRequest()
 .body(map);
 }
 }

 @GetMapping("/{sessionId}")
 public ResponseEntity<?> getMessagesBySessionId(
 @PathVariable Long sessionId) {

 List<ChatMessage> messages =
 chatMessageService
 .getMessagesBySessionId(
 sessionId);

 if(messages.isEmpty()) {

 Map<String,String> map =
 new HashMap<>();

 map.put(
 "message",
 "Session not found"
 );

 return ResponseEntity
 .status(404)
 .body(map);
 }

 return ResponseEntity.ok(messages);
 }
     @PutMapping("/{id}/read")
    public ResponseEntity<?> markAsRead(
            @PathVariable Long id) {

        try {

            return ResponseEntity
                    .ok(
                            chatMessageService
                                    .markAsRead(id)
                    );

        } catch(Exception e) {

            Map<String,String> map =
                    new HashMap<>();

            map.put(
                    "message",
                    "Message not found"
            );

            return ResponseEntity
                    .status(404)
                    .body(map);
        }
    }
}
