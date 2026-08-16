package com.examly.springapp.controller;
import com.examly.springapp.model.SessionQueue;
import com.examly.springapp.service.SessionQueueService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/queue")
public class SessionQueueController {
    @Autowired
    private SessionQueueService service;
    @PostMapping
    public ResponseEntity<SessionQueue> create(@RequestBody SessionQueue queueItem) {
        return ResponseEntity.ok(service.save(queueItem));
    }
    @GetMapping
    public ResponseEntity<List<SessionQueue>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
