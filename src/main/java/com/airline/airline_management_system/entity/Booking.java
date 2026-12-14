package com.airline.airline_management_system.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Entity
@Data
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long flightId;
    @Min(value = 1, message = "Seats booked must be at least 1")
    private Integer seatsBooked;
    private double totalPrice;
}



