package com.mobassera.tickets.dtos;
import java.util.List;
import com.mobassera.tickets.dtos.CreateTicketTypeResponseDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;
import java.time.LocalDateTime;
import com.mobassera.tickets.enums.EventStatus;


@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class CreateEventResponseDto {
    
    private UUID id;
    private String name;
    private LocalDateTime start;
    private LocalDateTime end;
    private LocalDateTime salesStart;
    private LocalDateTime salesEnd;
    private String venue;
    private EventStatus status;
    private List<CreateTicketTypeResponseDto> ticketTypes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
