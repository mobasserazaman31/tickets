package com.mobassera.tickets.dtos;

import java.util.UUID;
import com.mobassera.tickets.enums.TicketValidationMethod;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class TicketValidationRequestDto {

    private UUID id;
    private TicketValidationMethod validationMethod;
    
}
