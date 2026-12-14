package com.airline.airline_management_system.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.airline.airline_management_system.dto.BookingDTO;
import com.airline.airline_management_system.entity.Booking;
import com.airline.airline_management_system.entity.Flight;
import com.airline.airline_management_system.repository.BookingRepository;
import com.airline.airline_management_system.repository.FlightRepository;

@Service
public class BookingService {
    @Autowired
    private BookingRepository bookingRepo;
    @Autowired
    private FlightRepository flightRepo;

    public Booking bookFlight(BookingDTO dto) {
        Flight flight = flightRepo.findById(dto.getFlightId()).orElseThrow(()-> new RuntimeException("Flight Not Found"));     
        if (flight.getSeatsAvailable() < dto.getSeatsBooked()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Not enough seats available");
        }
        // Reduce seats
        flight.setSeatsAvailable(
            flight.getSeatsAvailable() - dto.getSeatsBooked()
        );   
        flightRepo.save(flight);
        // Create booking
        Booking b = new Booking();
        b.setUserId(dto.getUserId());
        b.setFlightId(dto.getFlightId());
        b.setSeatsBooked(dto.getSeatsBooked());
        b.setTotalPrice(dto.getSeatsBooked() * flight.getPrice());

        return bookingRepo.save(b);
    }  
    public List<Booking> getAllBookings() {
        return bookingRepo.findAll();
    } 
    
//    public void cancelBooking(Long id){
//        bookingRepo.deleteById(id);
//    }
    public List<Booking> getBookingsByUser(
            Long userId){

        return bookingRepo.findByUserId(userId);
    }
    
    public void cancelBooking(Long id) {
		Booking booking = bookingRepo.findById(id).orElseThrow(()-> new RuntimeException("Booking Not Found"));
		Flight flight = flightRepo.findById(booking.getFlightId()).orElseThrow(()-> new RuntimeException("Flight Not Found"));
		flight.setSeatsAvailable(
				flight.getSeatsAvailable()+booking.getSeatsBooked());
		flightRepo.save(flight);
		bookingRepo.delete(booking);
	}

    
    

}



