package com.example.restInterface.api.dtos;


import java.time.LocalDateTime;

public record FlightRequestDTO(
                                 int long_registration,
                                 String departureLocation,
                                 LocalDateTime departureTime,
                                 String destinationLocation,
                                 LocalDateTime destinationTime) {
}