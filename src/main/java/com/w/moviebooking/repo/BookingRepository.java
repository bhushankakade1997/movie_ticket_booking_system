package com.w.moviebooking.repo;

import com.dw.w.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
 long countByUserId(Long userId);
 double sumByUserId(Long userId);
}