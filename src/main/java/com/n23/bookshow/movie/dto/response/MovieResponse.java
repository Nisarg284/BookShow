package com.n23.bookshow.movie.dto.response;

import java.time.LocalDate;

public record MovieResponse(

        Long id,
        String title,
        String description,
        Integer durationMinutes,
        String language,
        LocalDate releaseDate,
        boolean active

) {
}
