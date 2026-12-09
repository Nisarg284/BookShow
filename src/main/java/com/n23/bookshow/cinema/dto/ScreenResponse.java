package com.n23.bookshow.cinema.dto;

public record ScreenResponse(
        Long id,
        String name,
        Long cinemaId,
        String cinemaName
) {
}
