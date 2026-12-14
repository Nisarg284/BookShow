package com.n23.bookshow.showtime.entity;

import com.n23.bookshow.cinema.entity.SeatType;

import java.math.BigDecimal;

public record ShowSeatResponse(

        Long showSeatId,

        Long seatId,
        String rowLabel,
        Integer seatNumber,

        SeatType seatType,
        BigDecimal price,
        ShowSeatStatus status

) {
}
