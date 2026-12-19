package com.mobassera.tickets.dtos;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class ListTicketsTicketTypeResponseDto {

    private UUID id;
    private String eventName;
    private String name;
    private Double price;
    
}
