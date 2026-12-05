package com.mobassera.tickets.controllers;

import java.util.UUID;
import org.springframework.web.bind.annotation.PathVariable;
import com.mobassera.tickets.dtos.ListEventsResponseDto;
import com.mobassera.tickets.dtos.ListPublishedEventsResponseDto;
import com.mobassera.tickets.dtos.UpdateEventRequestDto;
import com.mobassera.tickets.dtos.UpdateEventResponseDto;
import com.mobassera.tickets.dtos.GetEventDetailsReponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.domain.UpdateEventRequest;
import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.services.EventService;

import jakarta.validation.Valid;

import com.mobassera.tickets.dtos.CreateEventRequestDto;
import com.mobassera.tickets.dtos.CreateEventResponseDto;
import com.mobassera.tickets.mappers.EventMapper;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
@Slf4j
public class EventController {

    private final EventService eventService;
    private final EventMapper eventMapper;

    @PostMapping
    public ResponseEntity<CreateEventResponseDto> createEvent(@AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody CreateEventRequestDto requestDto) {
        CreateEventRequest createEventRequest = eventMapper.fromDto(requestDto);
        UUID organizerId = UUID.fromString(jwt.getSubject());
        log.info("Creating event for organizer with ID {}", organizerId);
        Event event = eventService.createEvent(organizerId, createEventRequest);
        CreateEventResponseDto responseDto = eventMapper.toCreateEventResponseDto(event);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDto);
    }

    @GetMapping
    public ResponseEntity<Page<ListEventsResponseDto>> listEventsForOrganizer(@AuthenticationPrincipal Jwt jwt,
            Pageable pageable) {
        UUID organizerId = UUID.fromString(jwt.getSubject());
        log.info("Listing events for organizer with ID {}", organizerId);
        Page<ListEventsResponseDto> responseDto = eventService.listEventsForOrganizer(organizerId, pageable)
                .map(eventMapper::toListEventsResponseDto);
        return ResponseEntity.ok(responseDto);
    }

    @GetMapping("/{eventId}")
    public ResponseEntity<GetEventDetailsReponseDto> getEventDetails(@AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId) {
        UUID organizerId = UUID.fromString(jwt.getSubject());
        log.info("Getting details for event with ID {} for organizer with ID {}", eventId, organizerId);
        return eventService.getEventForOrganizer(organizerId, eventId).map(eventMapper::toGetEventDetailsReponseDto)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{eventId}")
    public ResponseEntity<UpdateEventResponseDto> updateEventForOrganizer(@AuthenticationPrincipal Jwt jwt,
            @PathVariable UUID eventId, @Valid @RequestBody UpdateEventRequestDto requestDto) {
        UUID organizerId = UUID.fromString(jwt.getSubject());
        log.info("Updating event with ID {} for organizer with ID {}", eventId, organizerId);
        UpdateEventRequest updateEventRequest = eventMapper.fromDto(requestDto);
        Event updatedEvent = eventService.updateEventForOrganizer(organizerId, eventId, updateEventRequest);
        UpdateEventResponseDto responseDto = eventMapper.toUpdateEventResponseDto(updatedEvent);
        return ResponseEntity.ok(responseDto);
    }

    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEventForOrganizer(@AuthenticationPrincipal Jwt jwt, @PathVariable UUID eventId) {
        UUID organizerId = UUID.fromString(jwt.getSubject());
        log.info("Deleting event with ID {} for organizer with ID {}", eventId, organizerId);
        eventService.deleteEventForOrganizer(organizerId, eventId);
        return ResponseEntity.noContent().build();
    }


}
