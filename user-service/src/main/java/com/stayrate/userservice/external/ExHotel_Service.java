package com.stayrate.userservice.external;

import com.stayrate.userservice.entity.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="HOTEL-SERVICE", fallback = HotelServiceFallback.class)
public interface ExHotel_Service {

    @GetMapping("/hotels/{hotelId}")
    public Hotel getHotel( @PathVariable("hotelId") String hotelId);

}
