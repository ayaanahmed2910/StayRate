package com.stayrate.userservice.entity;

import jakarta.persistence.*;
import lombok.*;
import org.antlr.v4.runtime.misc.NotNull;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="users")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
     @Column(name = "user_id")
     private String userId;

    @NotNull
    @Column(name= "user_name",nullable = false, length = 100)
    private String name;


    @Column(name="user_email",nullable = false, length = 100)
    private String email;

    @Column(name="user_about", length = 100)
    private  String about;


    @Transient
    private List<Rating> ratings = new ArrayList<>();


}
