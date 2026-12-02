package com.mobassera.tickets.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mobassera.tickets.domain.entities.Event;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
    
}
