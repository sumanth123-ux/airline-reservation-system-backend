package com.airline.airline_management_system.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class BookingDTO {

	@NotNull(message = "User Id is required")
    private Long userId;
	@NotNull(message = "Flight Id is required")
    private Long flightId;
	@Min(value = 1, message = "At least one seat must be booked")
    private Integer seatsBooked;
}

