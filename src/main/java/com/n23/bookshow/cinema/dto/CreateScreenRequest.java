package com.n23.bookshow.cinema.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateScreenRequest(

        @NotBlank
        @Size(max = 100)
        String name
) {
}
