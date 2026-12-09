package com.mobassera.tickets.mappers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.Instant;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.domain.entities.Ticket;
import com.mobassera.tickets.domain.entities.TicketType;
import com.mobassera.tickets.dtos.CreateEventRequestDto;
import com.mobassera.tickets.dtos.UpdateEventRequestDto;

class EventTimeMappingTest {
    @Test
    void mapsTimeZoneAndInstantsAcrossRequestsAndResponses() {
        EventMapper mapper = Mappers.getMapper(EventMapper.class);
        CreateEventRequestDto create = new CreateEventRequestDto();
        create.setTimeZone("America/New_York");
        create.setStart(LocalDateTime.parse("2027-06-15T18:00"));
        assertEquals(create.getTimeZone(), mapper.fromDto(create).getTimeZone());
        assertEquals(create.getStart(), mapper.fromDto(create).getStart());
        UpdateEventRequestDto update = new UpdateEventRequestDto();
        update.setTimeZone("America/New_York");
        assertEquals(update.getTimeZone(), mapper.fromDto(update).getTimeZone());

        Event event = new Event();
        event.setStart(Instant.parse("2027-06-15T22:00:00Z"));
        event.setEnd(Instant.parse("2027-06-16T02:00:00Z"));
        event.setTimeZone("America/New_York");
        assertEquals(event.getStart(), mapper.toCreateEventResponseDto(event).getStart());
        assertEquals(event.getTimeZone(), mapper.toCreateEventResponseDto(event).getTimeZone());
        assertEquals(event.getTimeZone(), mapper.toUpdateEventResponseDto(event).getTimeZone());
        assertEquals(event.getTimeZone(), mapper.toGetEventDetailsReponseDto(event).getTimeZone());
        assertEquals(event.getTimeZone(), mapper.toListEventsResponseDto(event).getTimeZone());
        assertEquals(event.getTimeZone(), mapper.toListPublishedEventsResponseDto(event).getTimeZone());
        assertEquals(event.getTimeZone(), mapper.toGetPublishedEventDetailsReponseDto(event).getTimeZone());

        TicketType ticketType = new TicketType();
        ticketType.setEvent(event);
        Ticket ticket = new Ticket();
        ticket.setTicketType(ticketType);
        var details = Mappers.getMapper(TicketMapper.class).toGetTicketDetailsResponseDto(ticket);
        assertEquals(event.getStart(), details.getEventStart());
        assertEquals(event.getEnd(), details.getEventEnd());
        assertEquals(event.getTimeZone(), details.getEventTimeZone());
    }
}
