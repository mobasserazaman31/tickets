package com.mobassera.tickets.controllers;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.mappers.EventMapper;
import com.mobassera.tickets.services.EventService;

class PublishedEventTimeResponseTest {
    @Test
    void responseContainsUtcInstantsAndTimeZone() throws Exception {
        UUID id = UUID.randomUUID();
        Event event = new Event();
        event.setStart(Instant.parse("2027-06-15T22:00:00Z"));
        event.setEnd(Instant.parse("2027-06-16T02:00:00Z"));
        event.setTimeZone("America/New_York");
        EventService service = mock(EventService.class);
        when(service.getPublishedEvent(id)).thenReturn(Optional.of(event));

        var mvc = MockMvcBuilders.standaloneSetup(
                new PublishedEventController(service, Mappers.getMapper(EventMapper.class))).build();
        mvc.perform(get("/api/v1/published-events/{eventId}", id))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.start").value("2027-06-15T22:00:00Z"))
                .andExpect(jsonPath("$.end").value("2027-06-16T02:00:00Z"))
                .andExpect(jsonPath("$.timeZone").value("America/New_York"));
    }
}
