package com.n23.bookshow.movie.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

public record CreateMovieRequest(

        @NotBlank
        @Size(max = 150)
        String title,

        @Size(max = 2000)
        String description,


        @NotNull
        @Positive
        Integer durationMinutes,


        @NotBlank
        @Size(max = 50)
        String language,

        LocalDate releaseDate
) {
}
