package com.mobassera.tickets.services.impl;

import com.mobassera.tickets.services.EventService;

import jakarta.transaction.Transactional;

import com.mobassera.tickets.repositories.UserRepository;
import com.mobassera.tickets.repositories.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import com.mobassera.tickets.exceptions.EventUpdateException;
import com.mobassera.tickets.exceptions.TicketTypeNotFoundException;
import com.mobassera.tickets.exceptions.UserNotFoundException;
import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.domain.UpdateEventRequest;
import com.mobassera.tickets.domain.UpdateTicketTypeRequest;
import java.util.function.Function;

import java.util.Objects;
import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.domain.entities.User;
import com.mobassera.tickets.enums.EventStatus;

import java.util.UUID;
import java.util.stream.Collectors;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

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
    @Transactional
    public Event createEvent(UUID organizerId, CreateEventRequest request) {
        log.info("Creating event for organizer with ID {}", organizerId);
        User organizer = userRepository.findById(organizerId)
                .orElseThrow(() -> new UserNotFoundException(String.format("User with ID %s not found", organizerId)));
        EventTimes times = EventTimes.resolve(request.getStart(), request.getEnd(), request.getTimeZone());
        Event event = new Event();
        event.setOrganizer(organizer);
        event.setName(request.getName());
        event.setStart(times.start());
        event.setEnd(times.end());
        event.setTimeZone(times.timeZone());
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

    @Override
    @Transactional
    public Event updateEventForOrganizer(UUID organizerId, UUID eventId, UpdateEventRequest request) {
        if (request.getId() == null)
            throw new EventUpdateException("Event ID must not be null");
        if (!eventId.equals(request.getId()))
            throw new EventUpdateException("Event ID mismatch");
        Event existingEvent = eventRepository.findByIdAndOrganizerId(eventId, organizerId)
                .orElseThrow(() -> new EventUpdateException(
                        String.format("Event with ID %s not found for organizer with ID %s", eventId, organizerId)));

        if (existingEvent.getStatus() != EventStatus.DRAFT) {
            throw new EventUpdateException("Only draft events can be updated.");
        }

        EventTimes times = EventTimes.resolve(request.getStart(), request.getEnd(), request.getTimeZone());
        existingEvent.setName(request.getName());
        existingEvent.setStart(times.start());
        existingEvent.setEnd(times.end());
        existingEvent.setTimeZone(times.timeZone());
        existingEvent.setVenue(request.getVenue());
        existingEvent.setStatus(request.getStatus());

        Set<UUID> ticketTypeIds = request.getTicketTypes().stream()
                .map(UpdateTicketTypeRequest::getId)
                .filter(Objects::nonNull)
                .collect(Collectors.toSet());

        existingEvent.getTicketTypes().removeIf(ticketType -> !ticketTypeIds.contains(ticketType.getId()));

        Map<UUID, TicketType> existingTicketTypesMap = existingEvent.getTicketTypes().stream()
                .collect(Collectors.toMap(TicketType::getId, Function.identity()));

        for (UpdateTicketTypeRequest ticketTypeRequest : request.getTicketTypes()) {
            TicketType ticketType;

            if (ticketTypeRequest.getId() == null) {
                ticketType = new TicketType();
                ticketType.setEvent(existingEvent);
                existingEvent.getTicketTypes().add(ticketType);
            } else {
                ticketType = existingTicketTypesMap.get(ticketTypeRequest.getId());
                if (ticketType == null) {
                    throw new TicketTypeNotFoundException(String.format(
                            "Ticket type with ID '%s' does not exist", ticketTypeRequest.getId()));
                }
            }

            ticketType.setName(ticketTypeRequest.getName());
            ticketType.setPrice(ticketTypeRequest.getPrice());
            ticketType.setDescription(ticketTypeRequest.getDescription());
            ticketType.setTotalAvailable(ticketTypeRequest.getTotalAvailable());
        }
        return eventRepository.save(existingEvent);
    }

    @Override
    public Page<Event> listPublishedEvents(Pageable pageable) {
        return eventRepository.findByStatus(EventStatus.PUBLISHED, pageable);
    }

    @Override
    public Page<Event> searchPublishedEvents(String query, Pageable pageable) {
        return eventRepository.searchEvents(query, pageable);
    }

    @Override
    public Optional<Event> getPublishedEvent(UUID eventId) {
        return eventRepository.findByIdAndStatus(eventId, EventStatus.PUBLISHED);
    }
}
