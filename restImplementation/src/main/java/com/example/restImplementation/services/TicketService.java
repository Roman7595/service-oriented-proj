package com.example.restImplementation.services;

import com.example.events.TicketPricedEvent;
import com.example.restImplementation.config.RabbitMQConfig;
import com.example.restImplementation.models.Flight;
import com.example.restImplementation.models.Ticket;
import com.example.restImplementation.repo.FlightRepository;
import com.example.restImplementation.repo.TicketRepository;
import com.example.restInterface.api.dtos.FlightResponseDTO;
import com.example.restInterface.api.dtos.PagedResponse;
import com.example.restInterface.api.dtos.RequestTicketDTO;
import com.example.restInterface.api.dtos.ResponseTicketDTO;
import grpc.demo.PriceServiceGrpc;
import grpc.demo.TicketPriceRequest;
import net.devh.boot.grpc.client.inject.GrpcClient;
import com.example.events.TicketCreateEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class TicketService {

    @GrpcClient("price-service")
    private PriceServiceGrpc.PriceServiceBlockingStub priceStub;

    private final TicketRepository ticketRepository;
    private final FlightRepository flightRepository;
    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public TicketService(TicketRepository ticketRepository, FlightRepository flightRepository, RabbitTemplate rabbitTemplate) {
        this.ticketRepository = ticketRepository;
        this.flightRepository = flightRepository;
        this.rabbitTemplate = rabbitTemplate;

    }


    public ResponseTicketDTO createTicket(RequestTicketDTO request) {


        var ticket = mapFromDto(request);

        ticketRepository.save(ticket);

        TicketCreateEvent event = new TicketCreateEvent(
                ticket.getId(),
                ticket.getNumber(),
                ticket.getStatus().ordinal(),
                ticket.getFlight().getId()
        );
        rabbitTemplate.convertAndSend(RabbitMQConfig.TICKET_EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_TICKET_CREATED, event);


        var grpcRequest = TicketPriceRequest.newBuilder().setUserId(ticket.getId()).build();
        var gRpcResponse = priceStub.calculateTicketPrice(grpcRequest);


        ticket.setPrice(gRpcResponse.getPrice());
        ticketRepository.save(ticket);


        TicketPricedEvent priceEvent = new TicketPricedEvent(
                ticket.getId(),
                ticket.getNumber(),
                ticket.getPrice()
        );
        rabbitTemplate.convertAndSend(RabbitMQConfig.TICKET_EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_TICKET_PRICED, priceEvent);


        return mapToDto(ticket);
    }

    public ResponseTicketDTO getById(long id){
        Ticket ticket = ticketRepository.getReferenceById(id);

        return mapToDto(ticket);
    }

    public PagedResponse<ResponseTicketDTO> getAllTickets(int page, int size ){


        Stream<Ticket> ticketStream = ticketRepository.findAll().stream()
                .sorted((b1, b2) ->  Long.valueOf(b1.getId()).compareTo(Long.valueOf(b2.getId()))); // Сортируем для консистентности

        List<ResponseTicketDTO> allTickets = new ArrayList<>();
        for (Ticket t :  ticketStream.toList()){
            allTickets.add(
                    mapToDto(t)
            );
        }



        int totalElements = allTickets.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, totalElements);

        List<ResponseTicketDTO> pageContent = (fromIndex > toIndex) ? List.of() : allTickets.subList(fromIndex, toIndex);

        return new PagedResponse<>(pageContent, page, size, totalElements, totalPages, page >= totalPages - 1);

    }

    public void deleteBook(Long id) {
        ticketRepository.delete(ticketRepository.getReferenceById(id));
    }

    public void deleteByFlightId(Long flightId){
    List<Ticket> ticketList = ticketRepository.findAll().stream().filter(ticket -> ticket.getFlight().getId().equals(flightId)).toList();

        for (Ticket ticket : ticketList){
            ticketRepository.delete(ticket);
        }
    }


    private Ticket mapFromDto(RequestTicketDTO ticket){
        Flight a = flightRepository.getReferenceById(ticket.flightId());
        return new Ticket(
            ticket.number(),
            a
        );
    }

    private ResponseTicketDTO mapToDto(Ticket ticket){

        return new ResponseTicketDTO(
                ticket.getId(),
                ticket.getNumber(),
                ticket.getStatus(),
                new FlightResponseDTO(
                        ticket.getFlight().getId(),
                        ticket.getFlight().getLongRegistration(),
                        ticket.getFlight().getDepartureLocation(),
                        ticket.getFlight().getDepartureTime(),
                        ticket.getFlight().getDestinationLocation(),
                        ticket.getFlight().getDestinationTime()
                )
        );
    }
}
