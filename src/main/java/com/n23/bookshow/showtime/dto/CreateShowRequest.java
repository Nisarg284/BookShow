package com.n23.bookshow.showtime.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CreateShowRequest(

        @NotNull
        @Positive
        Long movieId,

        @NotNull
        LocalDateTime startTime,


        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 8,fraction = 2)
        BigDecimal regularPrice,


        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 8,fraction = 2)
        BigDecimal premiumPrice,

        @NotNull
        @DecimalMin("0.01")
        @Digits(integer = 8, fraction = 2)
        BigDecimal reclinerPrice

) {
}
