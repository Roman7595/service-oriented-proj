package com.example.restImplementation.models;


import jakarta.persistence.*;

import java.time.LocalDateTime;
@Table(name="flights")
@Entity
public class Flight {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private int longRegistration;
    private String departureLocation;
    @Column(columnDefinition = "timestamp")
    private LocalDateTime departureTime;

    private String destinationLocation;
    @Column(columnDefinition = "timestamp")
    private LocalDateTime destinationTime;

    protected Flight() {
    }

    public Flight(int long_registration, String departureLocation, LocalDateTime departureTime, String destinationLocation, LocalDateTime destinationTime) {
        this.longRegistration = long_registration;
        this.departureLocation = departureLocation;
        this.departureTime = departureTime;
        this.destinationLocation = destinationLocation;
        this.destinationTime = destinationTime;
    }



    public Long getId() {
        return id;
    }

    public int getLongRegistration() {
        return longRegistration;
    }

    public String getDepartureLocation() {
        return departureLocation;
    }

    public LocalDateTime getDepartureTime() {
        return departureTime;
    }

    public String getDestinationLocation() {
        return destinationLocation;
    }

    public LocalDateTime getDestinationTime() {
        return destinationTime;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj.getClass() != Flight.class){
            return false;
        }
        return ((Flight) obj).getId().equals(this.id);
    }
}