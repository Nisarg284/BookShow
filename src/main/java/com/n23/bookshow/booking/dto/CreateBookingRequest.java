package com.n23.bookshow.booking.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.List;

public record CreateBookingRequest(


        @NotNull
        @Positive
        Long userId,

        List<@NotNull @Positive Long> showSeatIds

) {
}
