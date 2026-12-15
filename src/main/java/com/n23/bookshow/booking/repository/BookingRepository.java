package com.n23.bookshow.booking.repository;

import com.n23.bookshow.booking.entity.Booking;
import com.n23.bookshow.booking.entity.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findAllByStatusAndExpiresAtLessThanEqual(
            BookingStatus status,
            LocalDateTime currentTime
    );
}