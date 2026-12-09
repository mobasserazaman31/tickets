package com.mobassera.tickets.domain.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import jakarta.persistence.Column;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class EventValidationTest {

    @Test
    void startAndEndAreRequired() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Event event = new Event();
            assertEquals(1, validator.validateProperty(event, "start").size());
            assertEquals(1, validator.validateProperty(event, "end").size());
            event.setStart(LocalDateTime.of(2027, 6, 15, 18, 0));
            event.setEnd(LocalDateTime.of(2027, 6, 15, 22, 0));
            assertEquals(0, validator.validateProperty(event, "start").size());
            assertEquals(0, validator.validateProperty(event, "end").size());
        }
    }

    @Test
    void startAndEndColumnsAreNotNullable() throws NoSuchFieldException {
        assertFalse(Event.class.getDeclaredField("start").getAnnotation(Column.class).nullable());
        assertFalse(Event.class.getDeclaredField("end").getAnnotation(Column.class).nullable());
    }

    @Test
    void startMustBeBeforeEnd() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            Event event = new Event();
            LocalDateTime start = LocalDateTime.of(2027, 6, 15, 18, 0);
            event.setStart(start);
            event.setEnd(start.minusMinutes(1));
            assertEquals(1, validator.validateProperty(event, "validEventTimeRange").size());
            event.setEnd(start);
            assertEquals(1, validator.validateProperty(event, "validEventTimeRange").size());
            event.setEnd(start.plusMinutes(1));
            assertEquals(0, validator.validateProperty(event, "validEventTimeRange").size());
            event.setStart(null);
            assertEquals(0, validator.validateProperty(event, "validEventTimeRange").size());
            event.setStart(start);
            event.setEnd(null);
            assertEquals(0, validator.validateProperty(event, "validEventTimeRange").size());
        }
    }
}
