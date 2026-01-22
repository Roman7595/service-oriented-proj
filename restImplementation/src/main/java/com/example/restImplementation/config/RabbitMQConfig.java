package com.example.restImplementation.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.FanoutExchange;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {
    public static final String TICKET_EXCHANGE_NAME = "tickets-fanout";
    public static final String ROUTING_KEY_TICKET_CREATED = "ticket.created";
    public static final String AIRPLANE_EXCHANGE_NAME = "flights-exchange";
    public static final String ROUTING_KEY_AIRPLANE_CREATED = "flight.created";
    public static final String ROUTING_KEY_TICKET_PRICED = "ticket.priced";

    @Bean
    public MessageConverter jsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }



    @Bean
    public FanoutExchange ticketsExchange() {
        return new FanoutExchange(TICKET_EXCHANGE_NAME, true, false);
    }
    @Bean
    public TopicExchange flightsExchange() {
        return new TopicExchange(AIRPLANE_EXCHANGE_NAME);
    }

//    @Bean
//    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory, Jackson2JsonMessageConverter messageConverter) {
//        RabbitTemplate rabbitTemplate = new RabbitTemplate(connectionFactory);
//        rabbitTemplate.setMessageConverter(messageConverter);
//        // Устанавливаем callback для publisher confirms
//        rabbitTemplate.setConfirmCallback((correlationData, ack, cause) -> {
//            if (!ack) {
//                System.out.println("NACK: Message delivery failed! " + cause);
//            }
//        });
//        return rabbitTemplate;
//    }

}