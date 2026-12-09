package com.mobassera.tickets.dtos;
import java.util.List;
import com.mobassera.tickets.dtos.CreateTicketTypeResponseDto;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.UUID;
import java.time.LocalDateTime;
import java.time.Instant;
import com.mobassera.tickets.enums.EventStatus;


@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class CreateEventResponseDto {
    
    private UUID id;
    private String name;
    private Instant start;
    private Instant end;
    private String timeZone;
    private String venue;
    private EventStatus status;
    private List<CreateTicketTypeResponseDto> ticketTypes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
