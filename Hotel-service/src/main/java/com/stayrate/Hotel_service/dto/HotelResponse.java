package com.stayrate.Hotel_service.dto;

import com.stayrate.Hotel_service.entity.Hotel;

public record HotelResponse(
        String id,
        String name,
        String location,
        String about
) {

    // Turn the database entity into what the outside world (and user-service!) sees
    public static HotelResponse from(Hotel hotel) {
        return new HotelResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getLocation(),
                hotel.getAbout()
        );
    }
}
