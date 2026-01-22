package com.example.ticketAudit.listeners;

import com.rabbitmq.client.Channel;
import com.example.events.TicketCreateEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.amqp.support.AmqpHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class TicketEventListener {

    private static final Logger log = LoggerFactory.getLogger(TicketEventListener.class);
    private static final String EXCHANGE_NAME = "tickets-fanout";
    private static final String QUEUE_NAME = "ticket-queue";

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(
                            name = QUEUE_NAME,
                            durable = "true",
                            arguments = {
                                    @Argument(name = "x-dead-letter-exchange", value = "dlx-exchange"),
                                    @Argument(name = "x-dead-letter-routing-key", value = "dlq.ticket")
                            }),
                    exchange = @Exchange(name = EXCHANGE_NAME, type = "fanout", durable = "true"),
                    key = "ticket.created"
            )
    )
    public void handleTicketCreatedEvent(@Payload TicketCreateEvent event, Channel channel,
                                       @Header(AmqpHeaders.DELIVERY_TAG) long deliveryTag) throws IOException {
        try {
            log.info("Received TicketCreatedEvent: {}", event);
            if (event.number() == -1) {
                throw new RuntimeException("Simulating processing error for DLQ test");
            }
            log.info("Notification sent for new ticket '{}'!", event.number());

            channel.basicAck(deliveryTag, false);

        } catch (Exception e) {
            log.error("Failed to process event: {}. Sending to DLQ.", event, e);
            channel.basicNack(deliveryTag, false, false);
        }
    }

    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = "notification-queue.dlq", durable = "true"),
                    exchange = @Exchange(name = "dlx-exchange", type = "fanout", durable = "true"),
                    key = "dlq.ticket"
            )
    )
    public void handleDlqMessages(Object failedMessage) {
        log.error("!!! Received message in DLQ: {}", failedMessage);
    }
}
