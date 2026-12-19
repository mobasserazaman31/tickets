package com.mobassera.tickets.dtos;
import java.util.UUID;
import java.time.Instant;

import com.mobassera.tickets.enums.TicketStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class GetTicketDetailsResponseDto {

    private UUID id;
    private TicketStatus status;
    private Double price;
    private String description;
    private String eventName;
    private String eventVenue;
    private Instant eventStart;
    private Instant eventEnd;
    private String eventTimeZone;

    
}
