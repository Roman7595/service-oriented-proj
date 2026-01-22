package com.example.events;

import java.io.Serializable;

public record TicketCreateEvent(
    long ticketId,
    int number,
    int status,
    long airpaneId
) implements Serializable {
}
