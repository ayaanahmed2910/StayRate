package com.stayrate.Hotel_service.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record HotelRequest(

        @NotBlank(message = "Hotel name is required")
        @Size(max = 100, message = "Hotel name must be at most 100 characters")
        String name,

        @NotBlank(message = "Location is required")
        @Size(max = 100, message = "Location must be at most 100 characters")
        String location,

        @Size(max = 500, message = "About must be at most 500 characters")
        String about
) {
}
