package com.n23.bookshow.cinema.dto;

import com.n23.bookshow.cinema.entity.SeatType;

public record SeatResponse(

        Long id,
        String rowLabel,
        Integer seatNumber,
        SeatType seatType,
        boolean active,
        Long screenId,
        String screenName
) {
}
