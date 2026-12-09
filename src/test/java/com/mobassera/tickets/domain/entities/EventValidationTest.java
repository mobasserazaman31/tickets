package com.mobassera.tickets.domain.entities;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.time.Instant;
import java.time.temporal.ChronoUnit;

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
            event.setStart(Instant.parse("2027-06-15T22:00:00Z"));
            event.setEnd(Instant.parse("2027-06-16T02:00:00Z"));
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
            Instant start = Instant.parse("2027-06-15T22:00:00Z");
            event.setStart(start);
            event.setEnd(start.minus(1, ChronoUnit.MINUTES));
            assertEquals(1, validator.validateProperty(event, "validEventTimeRange").size());
            event.setEnd(start);
            assertEquals(1, validator.validateProperty(event, "validEventTimeRange").size());
            event.setEnd(start.plus(1, ChronoUnit.MINUTES));
            assertEquals(0, validator.validateProperty(event, "validEventTimeRange").size());
            event.setStart(null);
            assertEquals(0, validator.validateProperty(event, "validEventTimeRange").size());
            event.setStart(start);
            event.setEnd(null);
            assertEquals(0, validator.validateProperty(event, "validEventTimeRange").size());
        }
    }
}
