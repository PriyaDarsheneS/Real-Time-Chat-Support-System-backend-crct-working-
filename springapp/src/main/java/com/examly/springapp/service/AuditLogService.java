package com.examly.springapp.service;

import com.examly.springapp.model.AuditLog;
import com.examly.springapp.repository.AuditLogRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AuditLogService {

    private final AuditLogRepository repository;

    public AuditLogService(AuditLogRepository repository) {
        this.repository = repository;
    }

    public AuditLog save(AuditLog auditLog) {
        return repository.save(auditLog);
    }

    public List<AuditLog> findAll() {
        return repository.findAll();
    }
}
