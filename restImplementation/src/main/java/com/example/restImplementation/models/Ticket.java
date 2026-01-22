package com.example.restImplementation.models;


import com.example.restInterface.api.dtos.valueObjects.Status;
import jakarta.persistence.*;

@Table(name="tickets")
@Entity
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private int number;
    private Status status;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id")
    private Flight flight;
    @Column(nullable = true)
    private double price;

    public Ticket(int number, Flight flight) {
        this.number = number;
        this.flight = flight;
        this.status = Status.CREATED;
    }


    public void setPrice(double price) {
        if (this.status == Status.CREATED){
            this.price = price;
            this.status = Status.PRICED;
        }
    }

    public long getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public Status getStatus() {
        return status;
    }

    public double getPrice() {
        return price;
    }

    public Flight getFlight() {
        return flight;
    }

    protected Ticket() {
    }
}