package com.example.restInterface.api.dtos;

import com.example.restInterface.api.dtos.valueObjects.Status;

import java.time.LocalDateTime;

public record RequestTicketDTO(
         int number,
         Long flightId) {


}