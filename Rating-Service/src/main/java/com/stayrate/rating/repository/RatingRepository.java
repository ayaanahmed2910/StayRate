package com.stayrate.rating.repository;

import com.stayrate.rating.entity.Rating;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface RatingRepository  extends MongoRepository<Rating,String > {

    //Custom Finder Methods

    List<Rating>  findByUserId(String userId);

    List<Rating>  findByHotelId(String hotelId );

}
