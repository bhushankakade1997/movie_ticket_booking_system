package com.w.moviebooking.repo;

import com.dw.w.model.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import jakarta.persistence.LockModeType;
import java.util.List;

public interface SeatRepository extends JpaRepository<Seat, Long> {
 @Lock(LockModeType.PESSIMISTIC_WRITE)
 @Query("select s from Seat s where s.show.id = :showId and s.seatNumber in :seatNumbers")
 List<Seat> findForUpdateByShowAndNumbers(Long showId, java.util.List<String> seatNumbers);
 List<Seat> findByShowIdAndStatus(Long showId, Seat.Status status);
}