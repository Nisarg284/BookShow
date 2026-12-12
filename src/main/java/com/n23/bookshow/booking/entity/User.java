package com.n23.bookshow.booking.entity;


import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import lombok.Getter;

@Entity
@Table(name = "app_users")
@Getter
public class User {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false,length = 150)
    private String name;


    @Column(nullable = false,unique = true,length = 150)
    private String email;

    @Column(nullable = false)
    private boolean active = true;

    protected User(){

    }

    public User(String name,String email){
        this.name = name;
        this.email = email;
    }


}
