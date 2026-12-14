package com.airline.airline_management_system.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.airline.airline_management_system.dto.FlightDTO;
import com.airline.airline_management_system.entity.Flight;
import com.airline.airline_management_system.repository.FlightRepository;

@Service
public class FlightService {
    @Autowired
    private FlightRepository repo;
    // Add Flight
    public Flight addFlight(FlightDTO dto) {

        Flight f = new Flight();
        f.setFlightName(dto.getFlightName());
        f.setSource(dto.getSource());
        f.setDestination(dto.getDestination());
        f.setTravelDate(dto.getTravelDate());
        f.setPrice(dto.getPrice());
        f.setSeatsAvailable(dto.getSeatsAvailable());

        return repo.save(f);
    }
    // Get All Flights
    public List<Flight> getAllFlights() {
        return repo.findAll();
    } 
    
//    public void deleteFlight(Long id){
//        repo.deleteById(id);
//    }
    public void deleteFlight(Long id) {
		Flight flight = repo.findById(id).orElseThrow(() -> new RuntimeException("Flight Not Found"));
		repo.delete(flight);
	}
    public Flight updateFlight(Long id, FlightDTO dto) {
        Flight f = repo.findById(id).orElseThrow(() -> new RuntimeException("Flight Not Found"));
        f.setFlightName(dto.getFlightName());
        f.setSource(dto.getSource());
        f.setDestination(dto.getDestination());
        f.setTravelDate(dto.getTravelDate());
        f.setPrice(dto.getPrice());
        f.setSeatsAvailable(dto.getSeatsAvailable());

        return repo.save(f);
    }
    public List<Flight> searchFlights(
            String source,
            String destination,
            LocalDate travelDate){

        return repo.findBySourceAndDestinationAndTravelDate(
                source,
                destination,
                travelDate);
    }


}


