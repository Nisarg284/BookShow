package com.n23.bookshow.showtime.dto;

import com.n23.bookshow.showtime.entity.ShowStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ShowResponse(

        Long id,

        Long movieId,
        String movieTitle,

        Long ScreenId,
        String screenName,

        LocalDateTime startTime,
        LocalDateTime endTime,
        LocalDateTime screenAvailableAt,

        BigDecimal regularPrice,
        BigDecimal premiumPrice,
        BigDecimal reclinerPrice,

        ShowStatus status
) {
}
