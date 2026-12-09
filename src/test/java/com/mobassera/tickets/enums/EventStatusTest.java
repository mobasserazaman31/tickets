package com.mobassera.tickets.enums;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class EventStatusTest {

    @Test
    void supportsOnlyDraftAndPublished() {
        assertArrayEquals(new EventStatus[] {EventStatus.DRAFT, EventStatus.PUBLISHED}, EventStatus.values());
    }
}
