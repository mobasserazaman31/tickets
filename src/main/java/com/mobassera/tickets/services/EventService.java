package com.mobassera.tickets.services;
import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.domain.entities.Event;

import java.util.UUID;
public interface EventService {

    Event createEvent(UUID organizerId, CreateEventRequest request);
    
}
