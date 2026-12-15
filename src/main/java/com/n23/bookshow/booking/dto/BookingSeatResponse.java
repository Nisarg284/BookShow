package com.n23.bookshow.booking.dto;

import java.math.BigDecimal;

public record BookingSeatResponse(

        Long showSeatId,
        String rowLabel,
        Integer seatNumber,
        BigDecimal price
) {
}
