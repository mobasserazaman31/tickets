package com.mobassera.tickets.services.impl;

import com.mobassera.tickets.services.EventService;
import com.mobassera.tickets.repositories.UserRepository;
import com.mobassera.tickets.repositories.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.mobassera.tickets.exceptions.UserNotFoundException;
import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.domain.entities.User;

import java.util.UUID;
import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j 
public class EventServiceImpl implements EventService {

    private final UserRepository userRepository;
    private final EventRepository eventRepository;

    @Override
    public Event createEvent(UUID organizerId, CreateEventRequest request) {
        log.info("Creating event for organizer with ID {}", organizerId);
        User organizer = userRepository.findById(organizerId)
                .orElseThrow(() -> new UserNotFoundException(String.format("User with ID %s not found", organizerId)));
        Event event = new Event();
        event.setOrganizer(organizer);
        event.setName(request.getName());
        event.setStart(request.getStart());
        event.setEnd(request.getEnd());
        event.setSalesStart(request.getSalesStart());
        event.setSalesEnd(request.getSalesEnd());
        event.setVenue(request.getVenue());
        event.setStatus(request.getStatus());
        List<TicketType> ticketTypes = request.getTicketTypes().stream()
                .<TicketType>map(ticketTypeRequest -> {
                    TicketType ticketType = new TicketType();
                    ticketType.setName(ticketTypeRequest.getName());
                    ticketType.setPrice(ticketTypeRequest.getPrice());
                    ticketType.setTotalAvailable(ticketTypeRequest.getTotalAvailable());
                    ticketType.setDescription(ticketTypeRequest.getDescription());
                    ticketType.setEvent(event);
                    return ticketType;
                })
                .toList();
        event.setTicketTypes(ticketTypes);

        return eventRepository.save(event);
    }

    @Override
    public Page<Event> listEventsForOrganizer(UUID organizerId, Pageable pageable) {
        return eventRepository.findByOrganizerId(organizerId, pageable);
    }

    @Override
    public Optional<Event> getEventForOrganizer(UUID organizerId, UUID eventId) {
        return eventRepository.findByIdAndOrganizerId(eventId, organizerId);
    }

    
    

}
