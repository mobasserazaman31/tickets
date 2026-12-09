package com.mobassera.tickets.domain.entities;


import jakarta.persistence.Entity;
import java.time.LocalDateTime;
import jakarta.persistence.Table;
import jakarta.persistence.FetchType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import java.util.UUID;
import java.util.Objects;

import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

@Entity
@Table(name = "qr_codes")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QrCode {
    @Id
    @Column(updatable = false)
    private UUID id;

    @Column(nullable = false, columnDefinition = "TEXT") //?
    private String value;

    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "ticket_id", nullable = false, unique = true)
    private Ticket ticket;

    @CreatedDate 
    @Column(updatable = false, nullable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate 
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof QrCode qrCode)) {
            return false;
        }
        return Objects.equals(id, qrCode.id)
                && Objects.equals(value, qrCode.value)
                && Objects.equals(createdAt, qrCode.createdAt)
                && Objects.equals(updatedAt, qrCode.updatedAt);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, value, createdAt, updatedAt);
    }
}
