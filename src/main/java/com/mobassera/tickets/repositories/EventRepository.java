package com.mobassera.tickets.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.Optional;

import com.mobassera.tickets.domain.entities.Event;
import com.mobassera.tickets.enums.EventStatus;

import java.util.UUID;

public interface EventRepository extends JpaRepository<Event, UUID> {
    Page<Event> findByOrganizerId(UUID organizerId, Pageable pageable);

    Optional<Event> findByIdAndOrganizerId(UUID id, UUID organizerId);

    Page<Event> findByStatus(EventStatus published, Pageable pageable);

    @Query(
        value = "SELECT * FROM events WHERE status = 'PUBLISHED' AND " +
        "to_tsvector('english', COALESCE(name, '') || ' ' || COALESCE(venue, '')) " +
        "@@ plainto_tsquery('english', :searchTerm)",
        countQuery = "SELECT count(*) FROM events WHERE status = 'PUBLISHED' AND " +
                     "to_tsvector('english', COALESCE(name, '') || ' ' || COALESCE(venue, '')) " +
                     "@@ plainto_tsquery('english', :searchTerm)",
        nativeQuery = true
    )
    Page<Event> searchEvents(@Param("searchTerm") String searchTerm, Pageable pageable);

    Optional<Event> findByIdAndStatus(UUID id, EventStatus status);
}

/**
 * value = "SELECT * FROM events WHERE status = 'PUBLISHED' AND " + " => Select all columns from the events table, but only for events whose status is PUBLISHED. The + joins this Java string to the next line.
 * "to_tsvector('english', COALESCE(name, '') || ' ' || COALESCE(venue, '')) " + => Combine the event’s name and venue into one piece of text, then prepare it for an English full-text search.
 * COALESCE(name, '') uses an empty string if name is null; the same applies to venue.
 * || ' ' || joins the two values with a space.
 * to_tsvector('english', ...) turns the text into searchable words.
 * "@@ plainto_tsquery('english', :searchTerm)" => Turn the supplied searchTerm into an English search query. @@ checks whether the searchable words match it.
 * 
 * countQuery = "SELECT count(*) FROM events WHERE status = 'PUBLISHED' AND " + " => Count the number of matching events for pagination purposes.
 */