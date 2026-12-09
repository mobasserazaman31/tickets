package com.mobassera.tickets.domain.entities;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.OneToMany;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import com.mobassera.tickets.enums.EventStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.Instant;
import java.time.LocalDateTime;

@Entity
@Table(name = "events")
@Getter 
@Setter
@AllArgsConstructor 
@NoArgsConstructor
@Builder 
public class Event {

    @Id
    @Column(updatable = false)
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    @NotNull(message = "Event start cannot be null")
    @Column(name = "event_start", nullable = false)
    private Instant start;
 
    @NotNull(message = "Event end cannot be null")
    @Column(name = "event_end", nullable = false)
    private Instant end;

    @NotBlank(message = "Time zone cannot be blank")
    @Column(nullable = false)
    private String timeZone;

    @Column(nullable = false) 
    private String venue;

    @Column(nullable = false)
    @Enumerated (EnumType.STRING)
    private EventStatus status;

    /**
     * By default, organizer is optional. @ManyToOne defaults to optional = true, and @JoinColumn defaults to nullable = true, 
     * so the organizer_id column may be NULL?
     */
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "organizer_id")
    private User organizer;

    @ManyToMany (mappedBy = "attendingEvents") //attendingEvents is the field in User that maps this relationship
    private List<User> attendees = new ArrayList<>();

    @ManyToMany (mappedBy = "staffingEvents")
    private List<User> staff = new ArrayList<>();

    @OneToMany (mappedBy = "event", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TicketType> ticketTypes = new ArrayList<>();

    @CreatedDate
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @JsonIgnore
    @AssertTrue(message = "Event start must be before event end")
    public boolean isValidEventTimeRange() {
        return start == null || end == null || start.isBefore(end);
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Event event)) {
            return false;
        }
        return Objects.equals(id, event.id)
                && Objects.equals(name, event.name)
                && Objects.equals(start, event.start)
                && Objects.equals(end, event.end)
                && Objects.equals(timeZone, event.timeZone)
                && Objects.equals(venue, event.venue)
                && status == event.status
                && Objects.equals(createdAt, event.createdAt)
                && Objects.equals(updatedAt, event.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, start, end, timeZone, venue, status, createdAt, updatedAt);
    }

}
