package com.mobassera.tickets.dtos;
import java.util.ArrayList;
import java.util.List;
import com.mobassera.tickets.dtos.GetPublishedEventDetailsTicketTypeReponseDto;
import java.util.UUID;


import java.time.Instant;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data 
@AllArgsConstructor 
@NoArgsConstructor 
public class GetPublishedEventDetailsReponseDto {

    private UUID id;
    private String name;
    private Instant start;
    private Instant end;
    private String timeZone;
    private String venue;
    private List<GetPublishedEventDetailsTicketTypeReponseDto> ticketTypes = new ArrayList<>();

}
