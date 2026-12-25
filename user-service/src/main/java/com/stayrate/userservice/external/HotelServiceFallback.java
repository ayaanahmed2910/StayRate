package com.stayrate.userservice.external;

import com.stayrate.userservice.entity.Hotel;
import org.springframework.stereotype.Component;

@Component
public class HotelServiceFallback implements ExHotel_Service {

    @Override
    public Hotel getHotel(String hotelId) {
        Hotel hotel = new Hotel();
        hotel.setId(hotelId);
        hotel.setName("Hotel details unavailable");
        hotel.setLocation("unknown");
        hotel.setAbout("Hotel service is down right now, please try again later");
        return hotel;
    }
}
