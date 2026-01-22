package com.example.restImplementation.assemblers;


import com.example.restImplementation.controllers.FlightControllerImpl;
import com.example.restImplementation.controllers.TicketControllerImpl;
import com.example.restInterface.api.dtos.ResponseTicketDTO;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class TicketModelAssembler implements RepresentationModelAssembler<ResponseTicketDTO, EntityModel<ResponseTicketDTO>> {

    @Override
    public EntityModel<ResponseTicketDTO> toModel(ResponseTicketDTO ticket) {
        return EntityModel.of(ticket,
                linkTo(methodOn(TicketControllerImpl.class).getTicket(ticket.getId())).withSelfRel(),
                linkTo(methodOn(FlightControllerImpl.class).getFlight(ticket.getFlight().getId())).withRel("flight"),
                linkTo(methodOn(TicketControllerImpl.class).getAllTickets(0, 10)).withRel("collection")
        );
    }
}
