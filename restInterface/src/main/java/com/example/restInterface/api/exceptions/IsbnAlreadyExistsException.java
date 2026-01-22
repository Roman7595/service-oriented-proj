package com.example.restInterface.api.exceptions;

public class IsbnAlreadyExistsException extends RuntimeException {
    public IsbnAlreadyExistsException(String isbn) {
        super("Ticket with ISBN= %s already exists".formatted(isbn));
    }
}