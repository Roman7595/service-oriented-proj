package com.example.restImplementation.controllers;

import com.example.restImplementation.assemblers.TicketModelAssembler;
import com.example.restImplementation.services.TicketService;
import com.example.restInterface.api.dtos.PagedResponse;
import com.example.restInterface.api.dtos.RequestTicketDTO;
import com.example.restInterface.api.dtos.ResponseTicketDTO;
import com.example.restInterface.api.endpoints.TicketController;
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
public class TicketControllerImpl implements TicketController {
    private final TicketService ticketService;
    private final TicketModelAssembler ticketModelAssembler;
    private final PagedResourcesAssembler<ResponseTicketDTO> pagedResourcesAssembler;

    @Autowired
    public TicketControllerImpl(TicketService ticketService, TicketModelAssembler ticketModelAssembler, PagedResourcesAssembler<ResponseTicketDTO> pagedResourcesAssembler) {
        this.ticketService = ticketService;
        this.ticketModelAssembler = ticketModelAssembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }



    @Override
    public EntityModel<ResponseTicketDTO> getTicket(Long id) {

        return ticketModelAssembler.toModel(ticketService.getById(id));
    }

    @Override
    public EntityModel<ResponseTicketDTO> updateTicket(Long id, @Valid RequestTicketDTO request) {
        return null;
    }

    @Override
    public void deleteTicket(Long id) {
        ticketService.deleteBook(id);
    }

    @Override
    public ResponseEntity<EntityModel<ResponseTicketDTO>> createTicket(@Valid RequestTicketDTO request) {
        ResponseTicketDTO createdTicket = ticketService.createTicket(request);
        EntityModel<ResponseTicketDTO> entityModel = ticketModelAssembler.toModel(createdTicket);

        return ResponseEntity
                .created(entityModel.getRequiredLink("self").toUri())
                .body(entityModel);
    }


    @Override
    public PagedModel<EntityModel<ResponseTicketDTO>> getAllTickets(int page, int size) {
        PagedResponse<ResponseTicketDTO> pagedResponse = ticketService.getAllTickets(page, size);
        Page<ResponseTicketDTO> ticketPage = new PageImpl<>(
                pagedResponse.content(),
                PageRequest.of(pagedResponse.pageNumber(), pagedResponse.pageSize()),
                pagedResponse.totalElements()
        );

        return pagedResourcesAssembler.toModel(ticketPage, ticketModelAssembler);
    }
}
