package com.airline.airline_management_system.entity;

import java.time.LocalDate;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Flight {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    private String flightName;
    
    @NotBlank
    private String source;
    
    @NotBlank
    private String destination;
   
    @NotNull
    private LocalDate travelDate;
    
    @DecimalMin("1.0")
    private double price;
    
    @Min(1)
    private int seatsAvailable;
}


