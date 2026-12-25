package com.stayrate.userservice.external;

import com.stayrate.userservice.entity.Rating;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "RATING-SERVICE")
public interface RatingServiceClient {

    @GetMapping("/ratings/users/{userId}")
    List<Rating> getRatingOfUser(@PathVariable("userId") String userId);
}
