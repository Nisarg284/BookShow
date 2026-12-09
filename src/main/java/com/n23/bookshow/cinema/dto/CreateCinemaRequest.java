package com.n23.bookshow.cinema.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Value;

import java.io.Serializable;


public record CreateCinemaRequest(
    @Size(max = 150)
    @NotBlank
    String name,

    @NotBlank
    String address,

    @Size(max = 100)
    @NotBlank
    String city,

    @Size(max = 100)
    @NotBlank
    String state,

    @Size(max = 10)
    @NotBlank
    String pincode
){}