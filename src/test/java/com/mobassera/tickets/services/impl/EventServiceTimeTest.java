package com.mobassera.tickets.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;

import com.mobassera.tickets.domain.CreateEventRequest;
import com.mobassera.tickets.domain.UpdateEventRequest;
import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.User;
import com.mobassera.tickets.enums.EventStatus;
import com.mobassera.tickets.exceptions.InvalidEventTimeException;
import com.mobassera.tickets.repositories.EventRepository;
import com.mobassera.tickets.repositories.UserRepository;

class EventServiceTimeTest {
    @Test
    void createAndUpdateResolveLocalTimesBeforeSaving() {
        UserRepository users = mock(UserRepository.class);
        EventRepository events = mock(EventRepository.class);
        EventServiceImpl service = new EventServiceImpl(users, events);
        UUID organizerId = UUID.randomUUID();
        UUID eventId = UUID.randomUUID();
        when(users.findById(organizerId)).thenReturn(Optional.of(new User()));
        when(events.save(any(Event.class))).thenAnswer(invocation -> invocation.getArgument(0));
        CreateEventRequest create = new CreateEventRequest();
        create.setStart(LocalDateTime.parse("2027-06-15T18:00"));
        create.setEnd(LocalDateTime.parse("2027-06-15T22:00"));
        create.setTimeZone("America/New_York");
        Event event = service.createEvent(organizerId, create);
        assertEquals(Instant.parse("2027-06-15T22:00:00Z"), event.getStart());
        assertEquals("America/New_York", event.getTimeZone());

        event.setTicketTypes(new ArrayList<>(event.getTicketTypes()));
        event.setStatus(EventStatus.DRAFT);
        when(events.findByIdAndOrganizerId(eventId, organizerId)).thenReturn(Optional.of(event));
        UpdateEventRequest update = new UpdateEventRequest();
        update.setId(eventId);
        update.setStart(LocalDateTime.parse("2027-01-15T18:00"));
        update.setEnd(LocalDateTime.parse("2027-01-15T22:00"));
        update.setTimeZone("America/New_York");
        Event result = service.updateEventForOrganizer(organizerId, eventId, update);
        assertEquals(Instant.parse("2027-01-15T23:00:00Z"), result.getStart());
        assertEquals(Instant.parse("2027-01-16T03:00:00Z"), result.getEnd());
    }

    @Test
    void invalidUpdateDoesNotMutateEvent() {
        UserRepository users = mock(UserRepository.class);
        EventRepository events = mock(EventRepository.class);
        EventServiceImpl service = new EventServiceImpl(users, events);
        UUID organizerId = UUID.randomUUID();
        UUID eventId = UUID.randomUUID();
        Event event = new Event();
        event.setStatus(EventStatus.DRAFT);
        event.setName("Original");
        when(events.findByIdAndOrganizerId(eventId, organizerId)).thenReturn(Optional.of(event));
        UpdateEventRequest update = new UpdateEventRequest();
        update.setId(eventId);
        update.setName("Changed");
        update.setTimeZone("invalid");
        assertThrows(InvalidEventTimeException.class, () -> service.updateEventForOrganizer(organizerId, eventId, update));
        assertEquals("Original", event.getName());
        verify(events, never()).save(any(Event.class));
    }
}
