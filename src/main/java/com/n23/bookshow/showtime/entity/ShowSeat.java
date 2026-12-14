package com.n23.bookshow.showtime.entity;


import com.n23.bookshow.cinema.entity.Seat;
import com.n23.bookshow.movie.entity.Movie;
import jakarta.persistence.*;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "show_seats",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_show_seat",
                        columnNames = {"show_id","seat_id"}
                )
        },
        indexes = {
                @Index(
                        name = "idx_show_seat_status",
                        columnList = "show_id,status"
                )
        }
)
@Getter
public class ShowSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "show_id",nullable = false)
    private MovieShow movieShow;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "seat_id",nullable = false)
    private Seat seat;


    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal price;


    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private ShowSeatStatus status = ShowSeatStatus.AVAILABLE;


    @Column(name = "hold_expires_at")
    private LocalDateTime holdExpiresAt;

    @Version
    private Long version;

    protected ShowSeat(){

    }

    public ShowSeat(MovieShow movieShow, Seat seat, BigDecimal price) {
        this.movieShow = movieShow;
        this.seat = seat;
        this.price = price;
        this.status = ShowSeatStatus.AVAILABLE;
    }
}
