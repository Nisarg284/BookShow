package com.n23.bookshow.movie.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "movies")
@Getter
@Setter
@Builder
@AllArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;

    @Column(nullable = false,length = 150)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(nullable = false)
    private Integer durationMinutes;

    @Column(nullable = false,length = 50)
    private String language;

    private LocalDate releaseDate;

    @Column(nullable = false)
    private boolean active = true;

    protected Movie(){

    }

    public void updateDetails(
            String title,
            String description,
            Integer durationMinutes,
            String language,
            LocalDate releaseDate
    ){
        this.title = title;
        this.description = description;
        this.durationMinutes = durationMinutes;
        this.language = language;
        this.releaseDate = releaseDate;
    }

    public void deactivate(){
        this.active = false;
    }

}
