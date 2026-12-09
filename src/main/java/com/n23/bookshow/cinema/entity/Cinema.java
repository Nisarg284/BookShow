package com.n23.bookshow.cinema.entity;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cinemas")
@Getter
@Setter
public class Cinema {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(nullable = false)
    private Long id;


    @Column(nullable = false,length = 150)
    private String name;


    @Column(nullable = false)
    private String address;

    @Column(nullable = false,length = 100)
    private String city;


    @Column(nullable = false,length = 100)
    private String state;

    @Column(nullable = false,length = 10)
    private String pincode;

    @Column(nullable = false)
    private boolean active = true;


    @OneToMany(mappedBy = "cinema",fetch = FetchType.LAZY)
    private List<Screen> screens = new ArrayList<>();

    public Cinema(String name, String address, String city, String state, String pincode) {
        this.name = name;
        this.address = address;
        this.city = city;
        this.state = state;
        this.pincode = pincode;
    }

    protected Cinema() {

    }
}
