package com.n23.bookshow.cinema.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(
        name = "screens",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_screen_cinema_name",
                        columnNames = {"cinema_id","name"}
                )
        }
)
@Getter
@Setter
public class Screen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false,length = 100)
    private String name;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "cinema_id",nullable = false)
    private Cinema cinema;


    @OneToMany(mappedBy = "screen",fetch = FetchType.LAZY)
    private List<Seat> seats = new ArrayList<>();

    protected Screen(){

    }

    public void addSeat(Seat seat){
        this.seats.add(seat);
        seat.assignTo(this);
    }

    public Screen(String name, Cinema cinema) {
        this.name = name;
        this.cinema = cinema;
    }
}
