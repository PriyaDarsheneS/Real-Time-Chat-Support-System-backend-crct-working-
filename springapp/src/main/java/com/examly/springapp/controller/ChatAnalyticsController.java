package com.examly.springapp.controller;

import com.examly.springapp.model.ChatAnalytics;
import com.examly.springapp.service.ChatAnalyticsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/analytics")
public class ChatAnalyticsController {

    @Autowired
    private ChatAnalyticsService service;

    @PostMapping
    public ResponseEntity<ChatAnalytics> create(@RequestBody ChatAnalytics analytics) {
        return ResponseEntity.ok(service.save(analytics));
    }
 
    
    @GetMapping
    public ResponseEntity<List<ChatAnalytics>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
