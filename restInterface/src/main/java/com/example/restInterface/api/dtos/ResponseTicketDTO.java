package com.example.restInterface.api.dtos;

import com.example.restInterface.api.dtos.valueObjects.Status;
import lombok.EqualsAndHashCode;
import lombok.Value;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;


@Value
@EqualsAndHashCode(callSuper = false)
@Relation(collectionRelation = "tickets", itemRelation = "ticket")
public class ResponseTicketDTO  extends RepresentationModel<ResponseTicketDTO> {
    public Long id;
    public int number;
    public Status status;

    public FlightResponseDTO flight;


    public ResponseTicketDTO(long id, int number, Status status, FlightResponseDTO flightResponseDTO) {
        this.id = id;
        this.number = number;
        this.status = status;
        this.flight = flightResponseDTO;
    }
}