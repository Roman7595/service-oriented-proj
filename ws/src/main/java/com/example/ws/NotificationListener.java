package com.example.ws;


import com.example.events.TicketCreateEvent;
import com.example.events.TicketPricedEvent;
import com.example.ws.handler.NotificationWebSocketHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.Exchange;
import org.springframework.amqp.rabbit.annotation.Queue;
import org.springframework.amqp.rabbit.annotation.QueueBinding;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListener {
    private static final Logger log = LoggerFactory.getLogger(NotificationListener.class);
    private final NotificationWebSocketHandler notificationHandler;

    public NotificationListener(NotificationWebSocketHandler notificationHandler) {
        this.notificationHandler = notificationHandler;
    }

    @RabbitListener(bindings = @QueueBinding(
            value = @Queue(name = "ticket-queue", durable = "true"),
            exchange = @Exchange(name = "tickets-fanout", type = "fanout")))
    public void handleUserRatedEvent(TicketPricedEvent event) {
        log.info("Received event from RabbitMQ: {}", event);

        // Формируем сообщение для пользователя
        String userMessage = String.format(
                "{\"type\": \"Цена получена\", \"id билета\": %d, \"номер билета\": %d, \"цена\": \"%2f\"}",
                event.ticketId(),  event.number(), event.price()
        );
        System.out.println(userMessage);
        notificationHandler.broadcast(userMessage);
    }

}