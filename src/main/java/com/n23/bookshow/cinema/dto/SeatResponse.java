package com.n23.bookshow.cinema.dto;

public record SeatResponse(

        Long id,
        String rowLabel,
        Integer seatNumber,

        boolean active,
        Long screenId,
        String screenName
        ) {
}
