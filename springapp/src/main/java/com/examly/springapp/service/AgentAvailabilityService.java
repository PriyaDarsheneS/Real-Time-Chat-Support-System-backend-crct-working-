package com.examly.springapp.service;

import com.examly.springapp.model.AgentAvailability;
import com.examly.springapp.repository.AgentAvailabilityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AgentAvailabilityService {

    private final AgentAvailabilityRepository repository;

    public AgentAvailabilityService(AgentAvailabilityRepository repository) {
        this.repository = repository;
    }

    public AgentAvailability save(AgentAvailability availability) {
        return repository.save(availability);
    }

    public List<AgentAvailability> findAll() {
        return repository.findAll();
    }
}
