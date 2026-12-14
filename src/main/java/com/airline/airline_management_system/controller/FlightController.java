package com.airline.airline_management_system.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.airline.airline_management_system.dto.FlightDTO;
import com.airline.airline_management_system.entity.Flight;
import com.airline.airline_management_system.service.FlightService;

import jakarta.validation.Valid;

@RestController
@CrossOrigin(origins =  "*")
@RequestMapping("/flights")
public class FlightController {

    @Autowired
    private FlightService service;

    // Add Flight API
    @PostMapping("/add")
    public Flight addFlight(@Valid @RequestBody FlightDTO dto) {
        return service.addFlight(dto);
    }

    // Get All Flights API
    @GetMapping("/all")
    public List<Flight> getFlights() {
        return service.getAllFlights();
    }
    
    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id){
        service.deleteFlight(id);
    }
    
    @PutMapping("/update/{id}")
    public Flight update(@PathVariable Long id,@Valid @RequestBody FlightDTO dto) {
        return service.updateFlight(id, dto);
    }
    
    @GetMapping("/search")
    public List<Flight> searchFlights(
            @RequestParam String source,
            @RequestParam String destination,
            @RequestParam LocalDate travelDate){

        return service.searchFlights(
                source,
                destination,
                travelDate);
    }

}


