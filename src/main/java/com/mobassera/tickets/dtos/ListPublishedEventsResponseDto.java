package com.mobassera.tickets.dtos;
import java.time.Instant;
import java.util.UUID;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor 
@NoArgsConstructor 
@Data 
public class ListPublishedEventsResponseDto {
    private UUID id;
    private String name;
    private Instant start;
    private Instant end;
    private String timeZone;
    private String venue;
}
