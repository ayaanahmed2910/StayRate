package com.stayrate.userservice.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Id;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Hotel {

    private String id;

    private String  name;

    private String location;

    @Column(length = 500)
    private String about;

}
