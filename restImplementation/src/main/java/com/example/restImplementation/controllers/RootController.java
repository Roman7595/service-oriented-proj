package com.example.restImplementation.controllers;

import com.example.restInterface.api.endpoints.TicketController;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
@RequestMapping("/api")
public class RootController {

    @GetMapping
    public RepresentationModel<?> getRoot() {
        RepresentationModel<?> rootModel = new RepresentationModel<>();
        rootModel.add(
                linkTo(methodOn(TicketControllerImpl.class).getAllTickets(0,10)).withRel("tickets"),
                linkTo(methodOn(FlightControllerImpl.class).getAllFlights(0,10)).withRel("flights"),

                linkTo(RootController.class).slash("/swagger-ui.html").withRel("documentation")
        );
        return rootModel;
    }
}
