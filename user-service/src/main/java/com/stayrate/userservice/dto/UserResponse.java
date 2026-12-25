package com.stayrate.userservice.dto;

import com.stayrate.userservice.entity.Rating;
import com.stayrate.userservice.entity.User;

import java.util.List;

public record UserResponse(
        String userId,
        String name,
        String email,
        String about,
        List<Rating> ratings
) {

    // Turn a database entity into what we show the outside world
    public static UserResponse from(User user) {
        return new UserResponse(
                user.getUserId(),
                user.getName(),
                user.getEmail(),
                user.getAbout(),
                user.getRatings()
        );
    }
}
