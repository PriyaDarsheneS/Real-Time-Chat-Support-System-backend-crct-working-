package com.examly.springapp.controller;

import com.examly.springapp.model.AgentAvailability;
import com.examly.springapp.service.AgentAvailabilityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/availability")
public class AgentAvailabilityController {

    @Autowired
    private AgentAvailabilityService service;

    @PostMapping
    public ResponseEntity<AgentAvailability> create(@RequestBody AgentAvailability availability) {
        return ResponseEntity.ok(service.save(availability));
    }

    @GetMapping
    public ResponseEntity<List<AgentAvailability>> getAll() {
        return ResponseEntity.ok(service.findAll());
    }
}
