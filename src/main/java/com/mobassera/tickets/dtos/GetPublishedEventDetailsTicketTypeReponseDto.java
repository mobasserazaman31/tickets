
package com.mobassera.tickets.dtos;

import java.util.UUID;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class GetPublishedEventDetailsTicketTypeReponseDto {

    private UUID id;
    private String name;
    private Double price;
    private String description;

}