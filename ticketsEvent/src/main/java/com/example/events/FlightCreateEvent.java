package com.example.events;

import java.io.Serializable;
import java.time.LocalDateTime;

public record FlightCreateEvent(
    long ticketId,
    int longRegistration,
    String  departureLocation,
    LocalDateTime departureTime,
    String  destinationLocation,
    LocalDateTime destinationTime
) implements Serializable {
}
