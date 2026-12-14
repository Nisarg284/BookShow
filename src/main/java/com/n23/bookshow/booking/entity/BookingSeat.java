package com.n23.bookshow.booking.entity;


import com.n23.bookshow.showtime.entity.ShowSeat;
import jakarta.persistence.*;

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
public class BookingSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "booking_id",nullable = false)
    private Booking booking;

    private ShowSeat showSeat
}
