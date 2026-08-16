package com.examly.springapp.service;

import com.examly.springapp.model.SessionQueue;
import com.examly.springapp.repository.SessionQueueRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SessionQueueService {

    private final SessionQueueRepository repository;

    public SessionQueueService(SessionQueueRepository repository) {
        this.repository = repository;
    }

    public SessionQueue save(SessionQueue queueItem) {
        return repository.save(queueItem);
    }

    public List<SessionQueue> findAll() {
        return repository.findAll();
    }
}
