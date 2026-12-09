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

    @Test
    void createAndUpdateRequireStartBeforeEnd() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            LocalDateTime start = LocalDateTime.of(2027, 6, 15, 18, 0);
            for (EventStatus status : EventStatus.values()) {
                CreateEventRequestDto create = new CreateEventRequestDto();
                UpdateEventRequestDto update = new UpdateEventRequestDto();
                create.setStatus(status);
                update.setStatus(status);
                create.setStart(start);
                update.setStart(start);

                for (LocalDateTime end : new LocalDateTime[] {start.minusMinutes(1), start, start.plusMinutes(1)}) {
                    create.setEnd(end);
                    update.setEnd(end);
                    int expectedViolations = start.isBefore(end) ? 0 : 1;
                    assertEquals(expectedViolations, validator.validateProperty(create, "validEventTimeRange").size());
                    assertEquals(expectedViolations, validator.validateProperty(update, "validEventTimeRange").size());
                }
                create.setStart(null);
                update.setStart(null);
                assertEquals(0, validator.validateProperty(create, "validEventTimeRange").size());
                assertEquals(0, validator.validateProperty(update, "validEventTimeRange").size());
                create.setStart(start);
                update.setStart(start);
                create.setEnd(null);
                update.setEnd(null);
                assertEquals(0, validator.validateProperty(create, "validEventTimeRange").size());
                assertEquals(0, validator.validateProperty(update, "validEventTimeRange").size());
            }

        }
    }

    @Test
    void createAndUpdateRequireTimeZone() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            CreateEventRequestDto create = new CreateEventRequestDto();
            UpdateEventRequestDto update = new UpdateEventRequestDto();
            for (String zone : new String[] {null, "", "   ", "America/New_York"}) {
                create.setTimeZone(zone);
                update.setTimeZone(zone);
                int expected = zone == null || zone.isBlank() ? 1 : 0;
                assertEquals(expected, validator.validateProperty(create, "timeZone").size());
                assertEquals(expected, validator.validateProperty(update, "timeZone").size());
            }
        }
    }
}
