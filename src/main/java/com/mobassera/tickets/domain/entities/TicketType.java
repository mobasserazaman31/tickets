package com.mobassera.tickets.domain.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import java.time.LocalDateTime;
import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import java.util.UUID;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

@Entity 
@Table(name = "ticket_types")
@Getter 
@Setter 
@NoArgsConstructor 
@AllArgsConstructor 
@Builder 
public class TicketType {

    @Id
    @Column(updatable = false)
    @GeneratedValue (strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false)
    private String name;

    private String description;

    @Column(nullable = false)
    private Double price;

    @NotNull(message = "Total available cannot be null")
    @Positive(message = "Total available must be positive")
    @Column(nullable = false)
    private Integer totalAvailable;

    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id")
    private Event event;

    @OneToMany(mappedBy = "ticketType", cascade = CascadeType.ALL)
    private List<Ticket> tickets = new ArrayList<>();

    @CreatedDate 
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TicketType ticketType)) {
            return false;
        }
        return Objects.equals(id, ticketType.id)
                && Objects.equals(name, ticketType.name)
                && Objects.equals(description, ticketType.description) 
                && Objects.equals(price, ticketType.price)
                && Objects.equals(totalAvailable, ticketType.totalAvailable)
                && Objects.equals(createdAt, ticketType.createdAt)
                && Objects.equals(updatedAt, ticketType.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, description, price, totalAvailable, createdAt, updatedAt);
    }

}
