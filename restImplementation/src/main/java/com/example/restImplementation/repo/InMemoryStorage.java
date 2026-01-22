//package com.example.restImplementation.repo;
//
//import com.example.restImplementation.models.Flight;
//import com.example.restImplementation.models.Ticket;
//import jakarta.annotation.PostConstruct;
//import org.springframework.stereotype.Component;
//
//import java.time.LocalDateTime;
//import java.util.Map;
//import java.util.concurrent.ConcurrentHashMap;
//
//@Component
//public class InMemoryStorage {
//    public final Map<Long, Ticket> tickets = new ConcurrentHashMap<>();
//
//    public final Map<Long, Flight> flights = new ConcurrentHashMap<>();
//
//    @PostConstruct
//    public void init() {
//        Flight a0 = new Flight(0,"AAA",LocalDateTime.now(),"AAA",LocalDateTime.now());
//        Ticket t0 = new Ticket( 0, a0);
//        flights.put(a0.getId(),a0);
//        tickets.put(t0.getId(),t0);
//
//    }
//}