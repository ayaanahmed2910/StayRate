package com.stayrate.Hotel_service.controller;

import com.stayrate.Hotel_service.dto.HotelRequest;
import com.stayrate.Hotel_service.dto.HotelResponse;
import com.stayrate.Hotel_service.entity.Hotel;
import com.stayrate.Hotel_service.service.HotelService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/hotels")
@RequiredArgsConstructor
public class HotelController {

    private final HotelService hotelService;

    // create
    @PostMapping
    public ResponseEntity<HotelResponse> createHotel(@Valid @RequestBody HotelRequest request) {
        Hotel hotel = new Hotel();
        hotel.setName(request.name());
        hotel.setLocation(request.location());
        hotel.setAbout(request.about());

        Hotel saved = hotelService.create(hotel);
        return ResponseEntity.status(HttpStatus.CREATED).body(HotelResponse.from(saved));
    }

    // get single
    @GetMapping("/{hotelId}")
    public ResponseEntity<HotelResponse> getHotelById(@PathVariable String hotelId) {
        Hotel hotel = hotelService.getById(hotelId);
        return ResponseEntity.ok(HotelResponse.from(hotel));
    }

    // get all
    @GetMapping
    public ResponseEntity<List<HotelResponse>> getAll() {
        List<HotelResponse> hotels = hotelService.getAll()
                .stream()
                .map(HotelResponse::from)
                .toList();
        return ResponseEntity.ok(hotels);
    }
}
