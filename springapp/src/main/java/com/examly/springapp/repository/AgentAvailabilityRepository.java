package com.examly.springapp.repository;

import com.examly.springapp.model.AgentAvailability;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AgentAvailabilityRepository extends JpaRepository<AgentAvailability, Long> {
}
