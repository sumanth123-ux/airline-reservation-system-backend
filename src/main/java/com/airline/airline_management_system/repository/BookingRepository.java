package com.airline.airline_management_system.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import com.airline.airline_management_system.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {
	List<Booking> findByUserId(Long userId);
}

