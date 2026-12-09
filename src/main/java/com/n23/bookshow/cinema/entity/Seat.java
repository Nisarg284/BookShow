package com.n23.bookshow.cinema.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.springframework.web.bind.annotation.GetMapping;

@Entity
@Table(
        name = "seats",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_screen_seat_position",
                        columnNames = {"screen_id","row_label","seat_number"}
                )
        }
)
@Getter
@Setter
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(name = "row_label",nullable = false,length = 5)
    private String rowLabel;


    @Column(name = "seat_number",nullable = false)
    private Integer seatNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private SeatType seatType;

    @Column(nullable = false)
    private boolean active = true;


    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "screen_id",nullable = false)
    private Screen screen;

    protected Seat(){

    }

    public Seat(String rowLabel, Integer seatNumber, SeatType seatType) {
        this.rowLabel = rowLabel;
        this.seatNumber = seatNumber;
        this.seatType = seatType;
    }

    public void assignTo(Screen screen) {
        this.screen = screen;
    }
}
