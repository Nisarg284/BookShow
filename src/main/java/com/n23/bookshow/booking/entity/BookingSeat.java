package com.n23.bookshow.booking.entity;


import com.n23.bookshow.showtime.entity.ShowSeat;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;

@Entity
@Table(
        name = "booking_seats",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_booking_show_seat",
                        columnNames = {"booking_id","show_seat_id"}
                )
        }
)
@Getter
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "booking_id",nullable = false)
    private Booking booking;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "show_seat_id",nullable = false)
    private ShowSeat showSeat;


    @Column(
            name = "price_at_booking",
            nullable = false,
            precision = 10,
            scale = 2
    )
    private BigDecimal priceAtBooking;

    protected BookingSeat(){

    }

    public BookingSeat(Booking booking, ShowSeat showSeat, BigDecimal priceAtBooking) {
        this.booking = booking;
        this.showSeat = showSeat;
        this.priceAtBooking = priceAtBooking;
    }
}
