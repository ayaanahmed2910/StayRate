package com.stayrate.userservice.service;

import com.stayrate.userservice.entity.Hotel;
import com.stayrate.userservice.entity.Rating;
import com.stayrate.userservice.entity.User;
import com.stayrate.userservice.exception.ResourceNotFoundException;
import com.stayrate.userservice.external.ExHotel_Service;
import com.stayrate.userservice.external.RatingServiceClient;
import com.stayrate.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ExHotel_Service hotel_Service;
    private final RatingServiceClient ratingServiceClient;

    @Override
    public User saveUser(User user) {
        String randomeUserId = UUID.randomUUID().toString();
        user.setUserId(randomeUserId);
        return userRepository.save(user);
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public User getUser(String userId) {
        // 1. Read the user from OUR OWN database (PostgreSQL)
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User Given By ID is not found on Server " + userId));

        // 2. Ask RATING-SERVICE (another program!) for this user's ratings
        List<Rating> ratings = ratingServiceClient.getRatingOfUser(userId);

        // 3. For EACH rating, ask HOTEL-SERVICE (a third program!) for the hotel details
        for (Rating rating : ratings) {
            Hotel hotel = hotel_Service.getHotel(rating.getHotelId());
            rating.setHotel(hotel);
        }

        // 4. Attach them to the user so they appear in the JSON answer
        user.setRatings(ratings);

        return user;
    }

    @Override
    public User deleteUser(User userId) {
        return null;
    }

    @Override
    public User updateUser(User UserId) {
        return null;
    }
}
