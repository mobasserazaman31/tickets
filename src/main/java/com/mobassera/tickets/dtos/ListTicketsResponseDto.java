package com.mobassera.tickets.dtos;
import java.util.UUID;

import com.mobassera.tickets.enums.TicketStatus;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class ListTicketsResponseDto {

    private UUID id;
    private TicketStatus status;
    private ListTicketsTicketTypeResponseDto ticketType;

}
