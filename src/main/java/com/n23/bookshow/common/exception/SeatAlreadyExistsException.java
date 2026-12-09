package com.n23.bookshow.common.exception;

public class SeatAlreadyExistsException extends RuntimeException {
    public SeatAlreadyExistsException(String rowLabel,Integer seatNumber) {
        super("Seat "+rowLabel + seatNumber +" already exists");
    }
}
