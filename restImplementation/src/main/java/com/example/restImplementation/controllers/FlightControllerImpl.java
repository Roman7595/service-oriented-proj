package com.example.restImplementation.controllers;

import com.example.restImplementation.assemblers.FlightModelAssembler;
import com.example.restImplementation.services.FlightService;
import com.example.restInterface.api.dtos.*;
import com.example.restInterface.api.endpoints.FlightController;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;



@RestController
public class FlightControllerImpl implements FlightController {
    private final FlightService flightService;
    private final FlightModelAssembler flightModelAssembler;
    private final PagedResourcesAssembler<FlightResponseDTO> pagedResourcesAssembler;



    @Autowired
    public FlightControllerImpl(FlightService flightService, FlightModelAssembler flightModelAssembler, PagedResourcesAssembler<FlightResponseDTO> pagedResourcesAssembler) {
        this.flightService = flightService;
        this.flightModelAssembler = flightModelAssembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }


    @Override
    public EntityModel<FlightResponseDTO> getFlight(Long id) {
        return flightModelAssembler.toModel(flightService.getById(id));
    }

    @Override
    public EntityModel<FlightResponseDTO> updateFlight(Long id, @Valid FlightRequestDTO request) {
        return null;
    }

    @Override
    public void deleteFlight(Long id) {
        flightService.deleteFlight(id);
    }

    @Override
    public ResponseEntity<EntityModel<FlightResponseDTO>> createFlight(@Valid FlightRequestDTO request) {

        EntityModel<FlightResponseDTO> entityModel = flightModelAssembler.toModel(flightService.createFlight(request));
        return ResponseEntity
                .created(entityModel.getRequiredLink("self").toUri())
                .body(entityModel);
    }

    @Override
    public PagedModel<EntityModel<FlightResponseDTO>> getAllFlights(int page, int size) {
        PagedResponse<FlightResponseDTO> pagedResponse = flightService.getAllFlights(page, size);
        Page<FlightResponseDTO> ticketPage = new PageImpl<>(
                pagedResponse.content(),
                PageRequest.of(pagedResponse.pageNumber(), pagedResponse.pageSize()),
                pagedResponse.totalElements()
        );

        return pagedResourcesAssembler.toModel(ticketPage, flightModelAssembler);
    }
}
