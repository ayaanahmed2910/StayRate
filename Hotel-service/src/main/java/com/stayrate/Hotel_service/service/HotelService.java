package com.stayrate.Hotel_service.service;

import com.stayrate.Hotel_service.entity.Hotel;

import java.util.List;

public interface HotelService {

    // create
    Hotel create(Hotel hotel);

    // get all
    List<Hotel> getAll();

    // get single
    Hotel getById(String id);

}
