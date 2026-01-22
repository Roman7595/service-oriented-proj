package com.example.restImplementation.graphql;

import com.example.restImplementation.services.FlightService;
import com.example.restInterface.api.dtos.FlightRequestDTO;
import com.example.restInterface.api.dtos.FlightResponseDTO;
import com.example.restInterface.api.dtos.PagedResponse;
import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsMutation;
import com.netflix.graphql.dgs.DgsQuery;
import com.netflix.graphql.dgs.InputArgument;

import java.time.LocalDateTime;
import java.util.Map;

@DgsComponent
public class FlightDataFetcher {

    private final FlightService flightService;

    public FlightDataFetcher(FlightService flightService) {
        this.flightService = flightService;
    }

    @DgsQuery
    public PagedResponse<FlightResponseDTO> flights(int page, int size) {
        return flightService.getAllFlights(page, size);
    }

    @DgsQuery
    public FlightResponseDTO flightById(@InputArgument Long id) {
        return flightService.getById(id);
    }

    @DgsMutation
    public FlightResponseDTO createFlight(@InputArgument("input") Map<String, String> input) {
        FlightRequestDTO request = new FlightRequestDTO(Integer.parseInt(input.get("longRegistration")),
                input.get("departureLocation"), LocalDateTime.parse(input.get("departureTime")),
                input.get("destinationLocation"),LocalDateTime.parse(input.get("destinationTime")));
        return flightService.createFlight(request);
    }
}

