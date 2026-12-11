package com.n23.bookshow.showtime.entity;


import com.n23.bookshow.cinema.entity.Screen;
import com.n23.bookshow.movie.entity.Movie;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "movie_shows")
@Getter
@Setter
public class MovieShow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "movie_id",nullable = false)
    private Movie movie;

    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "screen_id",nullable = false)
    private Screen screen;


    @Column(nullable = false)
    private LocalDateTime startTime;

    @Column(nullable = false)
    private LocalDateTime endTime;

    @Column(nullable = false)
    private LocalDateTime screenAvailableAt;


    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal regularPrice;

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal premiumPrice;

    @Column(nullable = false,precision = 10,scale = 2)
    private BigDecimal reclinerPrice;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private ShowStatus status = ShowStatus.SCHEDULED;

    protected MovieShow(){

    }

    public MovieShow(Movie movie, Screen screen, LocalDateTime startTime, LocalDateTime endTime, LocalDateTime screenAvailableAt, BigDecimal regularPrice, BigDecimal premiumPrice, BigDecimal reclinerPrice) {
        this.movie = movie;
        this.screen = screen;
        this.startTime = startTime;
        this.endTime = endTime;
        this.screenAvailableAt = screenAvailableAt;
        this.regularPrice = regularPrice;
        this.premiumPrice = premiumPrice;
        this.reclinerPrice = reclinerPrice;
    }
}
