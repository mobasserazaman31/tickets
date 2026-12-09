package com.mobassera.tickets.controllers;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.UUID;

import org.junit.jupiter.api.Test;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import com.mobassera.tickets.mappers.EventMapper;
import com.mobassera.tickets.services.EventService;

class EventControllerMappingTest {

    @Test
    void deletingAnEventIsNotSupported() throws Exception {
        EventService service = mock(EventService.class);
        EventMapper mapper = mock(EventMapper.class);
        MockMvc mvc = MockMvcBuilders.standaloneSetup(new EventController(service, mapper)).build();

        mvc.perform(delete("/api/v1/events/{eventId}", UUID.randomUUID()))
                .andExpect(status().isMethodNotAllowed());

        verifyNoInteractions(service, mapper);
    }
}
