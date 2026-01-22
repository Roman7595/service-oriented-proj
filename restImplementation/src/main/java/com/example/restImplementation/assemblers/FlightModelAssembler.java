package com.example.restImplementation.assemblers;


import com.example.restImplementation.controllers.FlightControllerImpl;
import com.example.restInterface.api.dtos.FlightResponseDTO;
import org.springframework.hateoas.CollectionModel;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class FlightModelAssembler implements RepresentationModelAssembler<FlightResponseDTO, EntityModel<FlightResponseDTO>> {



    @Override
    public EntityModel<FlightResponseDTO> toModel(FlightResponseDTO flight) {
        return EntityModel.of(flight,
                linkTo(methodOn(FlightControllerImpl.class).getFlight(flight.getId())).withSelfRel(),
                linkTo(methodOn(FlightControllerImpl.class).getAllFlights(0, 10)).withRel("collection")

        );
    }

    @Override
    public CollectionModel<EntityModel<FlightResponseDTO>> toCollectionModel(Iterable<? extends FlightResponseDTO> entities) {
        return RepresentationModelAssembler.super.toCollectionModel(entities);
    }
}
