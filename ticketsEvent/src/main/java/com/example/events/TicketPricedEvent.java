package com.example.events;

import java.io.Serializable;

public record TicketPricedEvent(
    long ticketId,
    int number,
    double price
) implements Serializable {
}
