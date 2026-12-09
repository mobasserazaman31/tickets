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
    void createRequestRequiresTimesForEveryStatus() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            for (EventStatus status : EventStatus.values()) {
                CreateEventRequestDto request = new CreateEventRequestDto();
                request.setStatus(status);
                assertEquals(1, validator.validateProperty(request, "start").size());
                assertEquals(1, validator.validateProperty(request, "end").size());
                request.setStart(LocalDateTime.of(2027, 6, 15, 18, 0));
                request.setEnd(LocalDateTime.of(2027, 6, 15, 22, 0));
                assertEquals(0, validator.validateProperty(request, "start").size());
                assertEquals(0, validator.validateProperty(request, "end").size());
            }
        }
    }

    @Test
    void updateRequestRequiresTimesForEveryStatus() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            for (EventStatus status : EventStatus.values()) {
                UpdateEventRequestDto request = new UpdateEventRequestDto();
                request.setStatus(status);
                assertEquals(1, validator.validateProperty(request, "start").size());
                assertEquals(1, validator.validateProperty(request, "end").size());
                request.setStart(LocalDateTime.of(2027, 6, 15, 18, 0));
                request.setEnd(LocalDateTime.of(2027, 6, 15, 22, 0));
                assertEquals(0, validator.validateProperty(request, "start").size());
                assertEquals(0, validator.validateProperty(request, "end").size());
            }
        }
    }
}
