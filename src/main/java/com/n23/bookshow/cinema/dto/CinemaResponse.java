package com.n23.bookshow.cinema.dto;

public record CinemaResponse(
        Long id,
        String name,
        String address,
        String city,
        String state,
        String pincode,
        boolean active
) {
}
