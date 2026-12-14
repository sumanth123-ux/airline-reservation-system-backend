package com.airline.airline_management_system.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class FlightDTO {

	@NotBlank(message = "Flight Name is Required")
    private String flightName;
	
	@NotBlank(message = "Source is required")
    private String source;
	@NotBlank(message = "Destination is required")
    private String destination;
	@NotNull(message = "Travel Date is Required")
    private LocalDate travelDate;
	@Min(value = 1, message = "Price must be greater than 0")
    private double price;
	@Min(value = 1, message = "Seats must be greater than 0")
    private int seatsAvailable;
}

