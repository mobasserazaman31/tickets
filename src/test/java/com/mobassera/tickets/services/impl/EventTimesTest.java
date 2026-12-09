package com.mobassera.tickets.services.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Instant;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;

import com.mobassera.tickets.exceptions.InvalidEventTimeException;

class EventTimesTest {
    @Test
    void resolvesSummerAndWinterUsingZoneRules() {
        EventTimes summer = EventTimes.resolve(LocalDateTime.parse("2027-06-15T18:00"),
                LocalDateTime.parse("2027-06-15T22:00"), "America/New_York");
        assertEquals(Instant.parse("2027-06-15T22:00:00Z"), summer.start());
        assertEquals(Instant.parse("2027-06-16T02:00:00Z"), summer.end());
        EventTimes winter = EventTimes.resolve(LocalDateTime.parse("2027-01-15T18:00"),
                LocalDateTime.parse("2027-01-15T22:00"), "America/New_York");
        assertEquals(Instant.parse("2027-01-15T23:00:00Z"), winter.start());
    }

    @Test
    void rejectsInvalidZonesAndOrdering() {
        LocalDateTime start = LocalDateTime.parse("2027-06-15T18:00");
        for (String zone : new String[] {null, "", "EST", "+02:00", "Invalid/Zone"}) {
            assertThrows(InvalidEventTimeException.class, () -> EventTimes.resolve(start, start.plusHours(1), zone));
        }
        assertThrows(InvalidEventTimeException.class, () -> EventTimes.resolve(null, start, "America/New_York"));
        assertThrows(InvalidEventTimeException.class, () -> EventTimes.resolve(start, null, "America/New_York"));
        assertThrows(InvalidEventTimeException.class, () -> EventTimes.resolve(start, start, "America/New_York"));
        assertThrows(InvalidEventTimeException.class, () -> EventTimes.resolve(start, start.minusHours(1), "America/New_York"));
    }

    @Test
    void rejectsGapsAndOverlapsInEitherField() {
        for (String value : new String[] {"2027-03-14T02:30", "2027-11-07T01:30"}) {
            LocalDateTime time = LocalDateTime.parse(value);
            InvalidEventTimeException startError = assertThrows(InvalidEventTimeException.class,
                    () -> EventTimes.resolve(time, time.plusHours(2), "America/New_York"));
            assertTrue(startError.getMessage().contains("start"));
            InvalidEventTimeException endError = assertThrows(InvalidEventTimeException.class,
                    () -> EventTimes.resolve(time.minusHours(2), time, "America/New_York"));
            assertTrue(endError.getMessage().contains("end"));
        }
    }
}
