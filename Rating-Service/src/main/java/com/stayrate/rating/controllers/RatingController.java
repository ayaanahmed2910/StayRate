package com.stayrate.rating.controllers;


import com.stayrate.rating.entity.Rating;
import com.stayrate.rating.services.RatingService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ratings")
@AllArgsConstructor

public class RatingController {

        private final RatingService ratingservice;

    //create rating
    @PostMapping
    public ResponseEntity<Rating> create(@RequestBody Rating rating){
        return ResponseEntity.status(HttpStatus.CREATED).body(ratingservice.create(rating));

    }

    // get all
    @GetMapping
    public  ResponseEntity<List<Rating>> getRating(){
       return ResponseEntity.ok(ratingservice.getRatings());
     }

     //get UserId
    @GetMapping("/users/{userId}")
     public  ResponseEntity<List<Rating>> getRatingUserId( @PathVariable String userId){
         return ResponseEntity.ok(ratingservice.getRatingByUserId(userId));
     }

     // Get HotelId
    @GetMapping("/hotels/{hotelId}")
    public  ResponseEntity<List<Rating>> getRatingHotelId(  @PathVariable String hotelId){

        return ResponseEntity.ok(ratingservice.getRatingByHotelId(hotelId));
    }

}
