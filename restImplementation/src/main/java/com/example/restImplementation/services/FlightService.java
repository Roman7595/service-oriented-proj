package com.example.restImplementation.services;

import com.example.restImplementation.config.RabbitMQConfig;
import com.example.restImplementation.models.Flight;
import com.example.restImplementation.repo.FlightRepository;
import com.example.restInterface.api.dtos.FlightRequestDTO;
import com.example.restInterface.api.dtos.FlightResponseDTO;
import com.example.restInterface.api.dtos.PagedResponse;
import com.example.events.FlightCreateEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class FlightService {
    private final FlightRepository flightRepository;
    private final TicketService ticketService;
    private final RabbitTemplate rabbitTemplate;

    @Autowired
    public FlightService(FlightRepository flightRepository,TicketService ticketService, RabbitTemplate rabbitTemplate) {
        this.flightRepository = flightRepository;
        this.ticketService = ticketService;
        this.rabbitTemplate = rabbitTemplate;
    }


    public FlightResponseDTO createFlight(FlightRequestDTO request) {

        Flight flight = mapFromDto(request);

        flightRepository.save(flight);


        FlightCreateEvent event = new FlightCreateEvent(
                flight.getId(),
                flight.getLongRegistration(),
                flight.getDepartureLocation(),
                flight.getDepartureTime(),
                flight.getDestinationLocation(),
                flight.getDestinationTime()
        );
        rabbitTemplate.convertAndSend(RabbitMQConfig.AIRPLANE_EXCHANGE_NAME, RabbitMQConfig.ROUTING_KEY_AIRPLANE_CREATED, event);
        return mapToDto(flight);
    }

    public FlightResponseDTO getById(long id){
        Flight flight = flightRepository.getReferenceById(id);

        return mapToDto(flight);
    }

    public PagedResponse<FlightResponseDTO> getAllFlights(int page, int size ){

        Stream<Flight> flightStream = flightRepository.findAll()
                .stream()
                .sorted((b1, b2) ->  Long.valueOf(b1.getId()).compareTo(Long.valueOf(b2.getId()))); // Сортируем для консистентности

        List<FlightResponseDTO> allFlights = new ArrayList<>();
        for (Flight t :  flightStream.toList())
         allFlights.add(
            mapToDto(t)
         );

        int totalElements = allFlights.size();
        int totalPages = (int) Math.ceil((double) totalElements / size);
        int fromIndex = page * size;
        int toIndex = Math.min(fromIndex + size, totalElements);

        List<FlightResponseDTO> pageContent = (fromIndex > toIndex) ? List.of() : allFlights.subList(fromIndex, toIndex);

        return new PagedResponse<>(pageContent, page, size, totalElements, totalPages, page >= totalPages - 1);

    }

    public void deleteFlight(Long id) {

        ticketService.deleteByFlightId(id);
        flightRepository.delete(flightRepository.getReferenceById(id));
    }


    private Flight mapFromDto(FlightRequestDTO request){

        return new Flight(
                request.long_registration(),
                request.departureLocation(),
                request.departureTime(),
                request.destinationLocation(),
                request.destinationTime()
        );
    }

    private FlightResponseDTO mapToDto(Flight flight){

        return new FlightResponseDTO(
                flight.getId(),
                flight.getLongRegistration(),
                flight.getDepartureLocation(),
                flight.getDepartureTime(),
                flight.getDestinationLocation(),
                flight.getDestinationTime()
        );
    }
}
