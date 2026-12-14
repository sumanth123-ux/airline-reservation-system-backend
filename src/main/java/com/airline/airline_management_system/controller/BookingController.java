package com.airline.airline_management_system.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.airline.airline_management_system.dto.BookingDTO;
import com.airline.airline_management_system.entity.Booking;
import com.airline.airline_management_system.service.BookingService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/booking")
public class BookingController {

    @Autowired
    private BookingService service;

    @PostMapping("/book")
    public Booking book(@Valid @RequestBody BookingDTO dto) {
        return service.bookFlight(dto);
    }
    
    @GetMapping("/all")
    public List<Booking> allBookings() {
        return service.getAllBookings();
    }
    
    @DeleteMapping("/cancel/{id}")
    public void cancel(@PathVariable Long id){
        service.cancelBooking(id);
    }

    @GetMapping("/user/{userId}")
    public List<Booking> getBookingsByUser(@PathVariable Long userId) {
		return service.getBookingsByUser(userId);
	}
}


