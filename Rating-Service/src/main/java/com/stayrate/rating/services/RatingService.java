package com.stayrate.rating.services;


import com.stayrate.rating.entity.Rating;

import java.util.List;

public interface RatingService {
   // create

    Rating create(Rating  rating);

    // getallrating
      List<Rating> getRatings();


    // getAll by id
      List<Rating> getRatingByUserId(String userId);


  // Get All BY Hotel
   List<Rating> getRatingByHotelId(String hotelId);

}
