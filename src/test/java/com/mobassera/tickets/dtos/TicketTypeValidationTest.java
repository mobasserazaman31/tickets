package com.mobassera.tickets.dtos;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.Test;

import com.mobassera.tickets.domain.entities.TicketType;

import jakarta.persistence.Column;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;

class TicketTypeValidationTest {

    @Test
    void totalAvailableMustBePositiveInRequestsAndEntity() throws NoSuchFieldException {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            CreateTicketTypeRequestDto create = new CreateTicketTypeRequestDto();
            UpdateTicketTypeRequestDto update = new UpdateTicketTypeRequestDto();
            TicketType ticketType = new TicketType();

            for (Integer value : new Integer[] {null, -1, 0, 1, 42}) {
                create.setTotalAvailable(value);
                update.setTotalAvailable(value);
                ticketType.setTotalAvailable(value);
                int expected = value == null || value <= 0 ? 1 : 0;
                assertEquals(expected, validator.validateProperty(create, "totalAvailable").size());
                assertEquals(expected, validator.validateProperty(update, "totalAvailable").size());
                assertEquals(expected, validator.validateProperty(ticketType, "totalAvailable").size());
            }
        }
        assertFalse(TicketType.class.getDeclaredField("totalAvailable").getAnnotation(Column.class).nullable());
    }

    @Test
    void eventRequestsValidateNestedTicketTypes() {
        try (ValidatorFactory factory = Validation.buildDefaultValidatorFactory()) {
            Validator validator = factory.getValidator();
            CreateTicketTypeRequestDto createTicketType = new CreateTicketTypeRequestDto();
            UpdateTicketTypeRequestDto updateTicketType = new UpdateTicketTypeRequestDto();
            CreateEventRequestDto createEvent = new CreateEventRequestDto();
            UpdateEventRequestDto updateEvent = new UpdateEventRequestDto();
            createEvent.setTicketTypes(List.of(createTicketType));
            updateEvent.setTicketTypes(List.of(updateTicketType));

            for (Integer value : new Integer[] {null, 0, -1, 1}) {
                createTicketType.setTotalAvailable(value);
                updateTicketType.setTotalAvailable(value);
                boolean invalid = value == null || value <= 0;
                assertEquals(invalid, validator.validate(createEvent).stream()
                        .anyMatch(violation -> violation.getPropertyPath().toString().equals("ticketTypes[0].totalAvailable")));
                assertEquals(invalid, validator.validate(updateEvent).stream()
                        .anyMatch(violation -> violation.getPropertyPath().toString().equals("ticketTypes[0].totalAvailable")));
            }
        }
    }
}
