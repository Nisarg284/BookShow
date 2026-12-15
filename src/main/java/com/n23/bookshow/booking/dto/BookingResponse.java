package com.n23.bookshow.booking.dto;

import com.n23.bookshow.booking.entity.BookingStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record BookingResponse(

        Long bookingId,
        String bookingReference,
        Long showId,
        BookingStatus status,

        BigDecimal totalAmount,
        LocalDateTime expiresAt,
        List<BookingSeatResponse> seats
        ) {
}
