package com.mobassera.tickets.services.impl;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.util.List;

import com.mobassera.tickets.exceptions.InvalidEventTimeException;

record EventTimes(Instant start, Instant end, String timeZone) {

    static EventTimes resolve(LocalDateTime start, LocalDateTime end, String timeZone) {
        if (timeZone == null || !ZoneId.getAvailableZoneIds().contains(timeZone)) {
            throw new InvalidEventTimeException("timeZone must be a valid IANA time-zone ID.");
        }
        ZoneId zone = ZoneId.of(timeZone);
        Instant startInstant = resolveTime(start, zone, "start");
        Instant endInstant = resolveTime(end, zone, "end");
        if (!startInstant.isBefore(endInstant)) {
            throw new InvalidEventTimeException("Event start must be before event end.");
        }
        return new EventTimes(startInstant, endInstant, timeZone);
    }

    private static Instant resolveTime(LocalDateTime time, ZoneId zone, String field) {
        if (time == null) {
            throw new InvalidEventTimeException("Event " + field + " cannot be null.");
        }
        List<ZoneOffset> offsets = zone.getRules().getValidOffsets(time);
        if (offsets.isEmpty()) {
            throw new InvalidEventTimeException("Event " + field + " does not exist in " + zone + " due to a clock change.");
        }
        if (offsets.size() != 1) {
            throw new InvalidEventTimeException("Event " + field + " is ambiguous in " + zone + " due to a clock change.");
        }
        return time.toInstant(offsets.get(0));
    }
}
