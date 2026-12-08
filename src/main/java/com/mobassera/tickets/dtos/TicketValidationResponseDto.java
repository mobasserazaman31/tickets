package com.mobassera.tickets.dtos;
import java.util.UUID;
import com.mobassera.tickets.enums.TicketValidationStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data @AllArgsConstructor @NoArgsConstructor
public class TicketValidationResponseDto {

    private UUID ticketId;
    private TicketValidationStatus validationStatus;
    
}
