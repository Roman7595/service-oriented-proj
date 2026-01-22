package com.example.ticketAudit.listeners;

import com.example.events.FlightCreateEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class FlightEventListener {


    private static final Logger log = LoggerFactory.getLogger(FlightEventListener.class);

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "flight-queue", durable = "true"),
            exchange = @Exchange(name = "flights-exchange", type = "topic"),
            key = "flight.created"
    ))
    public void handleTicketCreation(FlightCreateEvent flightCreateEvent){
        log.info("Flight created: {}",flightCreateEvent);
    }
}
