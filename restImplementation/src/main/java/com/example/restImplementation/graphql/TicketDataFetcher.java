package com.example.restImplementation.graphql;

import com.example.restImplementation.services.TicketService;
import com.example.restInterface.api.dtos.FlightResponseDTO;
import com.example.restInterface.api.dtos.PagedResponse;
import com.example.restInterface.api.dtos.RequestTicketDTO;
import com.example.restInterface.api.dtos.ResponseTicketDTO;
import com.example.restInterface.api.dtos.valueObjects.Status;
import com.netflix.graphql.dgs.*;
import graphql.schema.DataFetchingEnvironment;

import java.util.Map;

@DgsComponent
public class TicketDataFetcher {

    private final TicketService ticketService;

    public TicketDataFetcher(TicketService ticketService) {
        this.ticketService = ticketService;
    }

    @DgsQuery
    public ResponseTicketDTO ticketById(@InputArgument Long id) {
        return ticketService.getById(id);
    }

    @DgsQuery
    public PagedResponse<ResponseTicketDTO> tickets(@InputArgument int page, @InputArgument int size) {
        return ticketService.getAllTickets( page, size);
    }

    @DgsData(parentType = "Ticket", field = "flight")
    public FlightResponseDTO flight(DataFetchingEnvironment dfe) {
        ResponseTicketDTO ticket = dfe.getSource();
        return ticket.getFlight();
    }

    @DgsData(parentType = "Ticket", field = "status")
    public Status status(DataFetchingEnvironment dfe) {
        ResponseTicketDTO ticket = dfe.getSource();
        return ticket.getStatus();
    }

    @DgsMutation
    public ResponseTicketDTO createTicket(@InputArgument("input") Map<String, Object> input) {
        RequestTicketDTO request = new RequestTicketDTO(
                Integer.parseInt( (String) input.get("number")),
                Long.parseLong( (String)  input.get("flightId"))
        );
        return ticketService.createTicket(request);
    }

}

