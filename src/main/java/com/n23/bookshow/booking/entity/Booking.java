package com.n23.bookshow.booking.entity;


import com.n23.bookshow.showtime.entity.MovieShow;
import jakarta.persistence.*;
import lombok.Getter;
import org.hibernate.annotations.ManyToAny;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "bookings")
@Getter
public class Booking {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(
            name = "booking_reference",
            nullable = false,
            unique = true,
            length = 36
    )
    private String bookingReference;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "user_id",nullable = false)
    private User user;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "show_id",nullable = false)
    private MovieShow show;


    @Column(nullable = false,precision = 12,scale = 2)
    private BigDecimal totalAmount;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 30)
    private BookingStatus status;


    @Column(nullable = false)
    private LocalDateTime expiresAt;


    @Column(nullable = false)
    private LocalDateTime createdAt;

    protected Booking(){

    }

    public Booking(User user, MovieShow show, BigDecimal totalAmount, LocalDateTime expiresAt, LocalDateTime createdAt) {
        this.bookingReference = UUID.randomUUID().toString();
        this.user = user;
        this.show = show;
        this.totalAmount = totalAmount;
        this.expiresAt = expiresAt;
        this.createdAt = createdAt;
        this.status = BookingStatus.PENDING_PAYMENT;
    }
}
