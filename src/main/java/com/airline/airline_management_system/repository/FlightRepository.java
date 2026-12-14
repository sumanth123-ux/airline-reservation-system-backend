package com.airline.airline_management_system.repository;




import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.airline.airline_management_system.entity.Flight;

public interface FlightRepository extends JpaRepository<Flight, Long> {

	List<Flight> findBySourceAndDestinationAndTravelDate(
			String source,
			String destination,
			LocalDate travelDate
			);
	
}

