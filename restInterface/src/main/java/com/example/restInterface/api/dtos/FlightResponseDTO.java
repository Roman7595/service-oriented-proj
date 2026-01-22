package com.example.restInterface.api.dtos;

import lombok.EqualsAndHashCode;
import lombok.Value;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;


@Value
@EqualsAndHashCode(callSuper = false)
@Relation(collectionRelation = "flights", itemRelation = "flight")
public class FlightResponseDTO extends RepresentationModel<FlightResponseDTO> {
    public Long id;
    public int long_registration;
    public String departureLocation;
    public LocalDateTime departureTime;

    public String destinationLocation;
    public LocalDateTime destinationTime;

    public FlightResponseDTO(Long id, int longRegistration, String departureLocation, LocalDateTime departureTime, String destinationLocation, LocalDateTime destinationTime) {
        this.id = id;
        this.long_registration = longRegistration;
        this.departureLocation = departureLocation;
        this.departureTime = departureTime;
        this.destinationLocation = destinationLocation;
        this.destinationTime = destinationTime;
    }
}