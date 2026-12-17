package com.n23.bookshow.common.exception;

public class SeatUnavailableException extends RuntimeException {
    public SeatUnavailableException(Long showSeatId) {
        super("Seat is not available. ShowSeat ID: "+showSeatId);
    }
}
