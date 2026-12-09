package com.mobassera.tickets.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import com.mobassera.tickets.exceptions.InvalidEventTimeException;

class InvalidEventTimeHandlerTest {
    @Test
    void invalidTimeReturnsBadRequestWithReason() {
        var response = new GlobalExceptionHandler().handleInvalidEventTimeException(
                new InvalidEventTimeException("Event start is ambiguous"));
        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertEquals("Event start is ambiguous", response.getBody().getError());
    }
}
