package com.mobassera.tickets.dtos;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.mobassera.tickets.enums.EventStatus;

import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class EventRequestValidationTest {

    @Test
    void createRequestRequiresTimesOnlyWhenPublished() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            CreateEventRequestDto request = new CreateEventRequestDto();
            request.setStatus(EventStatus.DRAFT);
            assertEquals(0, validator.validateProperty(request, "validPublishedEvent").size());

            request.setStatus(EventStatus.PUBLISHED);
            assertEquals(1, validator.validateProperty(request, "validPublishedEvent").size());
            request.setStart(LocalDateTime.of(2027, 6, 15, 18, 0));
            assertEquals(1, validator.validateProperty(request, "validPublishedEvent").size());
            request.setEnd(LocalDateTime.of(2027, 6, 15, 22, 0));
            assertEquals(0, validator.validateProperty(request, "validPublishedEvent").size());
            request.setStart(null);
            assertEquals(1, validator.validateProperty(request, "validPublishedEvent").size());
        }
    }

    @Test
    void updateRequestRequiresTimesOnlyWhenPublished() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            UpdateEventRequestDto request = new UpdateEventRequestDto();
            request.setStatus(EventStatus.DRAFT);
            assertEquals(0, validator.validateProperty(request, "validPublishedEvent").size());

            request.setStatus(EventStatus.PUBLISHED);
            assertEquals(1, validator.validateProperty(request, "validPublishedEvent").size());
            request.setStart(LocalDateTime.of(2027, 6, 15, 18, 0));
            assertEquals(1, validator.validateProperty(request, "validPublishedEvent").size());
            request.setEnd(LocalDateTime.of(2027, 6, 15, 22, 0));
            assertEquals(0, validator.validateProperty(request, "validPublishedEvent").size());
            request.setStart(null);
            assertEquals(1, validator.validateProperty(request, "validPublishedEvent").size());
        }
    }
}
