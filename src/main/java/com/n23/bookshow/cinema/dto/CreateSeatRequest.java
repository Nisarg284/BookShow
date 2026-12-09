package com.n23.bookshow.cinema.dto;

import com.n23.bookshow.cinema.entity.SeatType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record CreateSeatRequest(


        @NotBlank
        @Pattern(
                regexp = "^[A-Za-z]{1,5}",
                message = "Row label must contain 1 to 5 letters"
        )
        String rowLabel,


        @NotNull
        @Positive
        Integer seatNumber,

        @NotNull
        SeatType seatType
) {
}
