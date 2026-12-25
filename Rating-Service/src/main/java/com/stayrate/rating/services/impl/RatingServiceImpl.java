package com.stayrate.rating.services.impl;

import com.stayrate.rating.entity.Rating;
import com.stayrate.rating.repository.RatingRepository;
import com.stayrate.rating.services.RatingService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RatingServiceImpl  implements RatingService {

    private final RatingRepository ratingrepository;


    @Override
    public Rating create(Rating rating) {
        return  ratingrepository.save(rating);
    }

    @Override
    public List<Rating> getRatings() {
        return ratingrepository.findAll();
    }

    @Override
    public List<Rating> getRatingByUserId(String userId) {
        return  ratingrepository.findByUserId(userId);
    }

    @Override
    public List<Rating> getRatingByHotelId(String hotelId) {
        return ratingrepository.findByHotelId(hotelId);
    }
}
