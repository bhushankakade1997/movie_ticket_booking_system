package com.w.moviebooking.service;

import com.dw.w.model.*;
import com.dw.w.repo.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class BookingService {
 private final SeatRepository seatRepo;
 private final BookingRepository bookingRepo;
 private final ShowRepository showRepo;
 private final UserRepository userRepo;
 private final PromoRepository promoRepo;
 public BookingService(SeatRepository s, BookingRepository b, ShowRepository sh, UserRepository u, PromoRepository p){
  this.seatRepo=s;this.bookingRepo=b;this.showRepo=sh;this.userRepo=u;this.promoRepo=p;
 }
 @Transactional
 public Booking book(Long userId, Long showId, List<String> seatNumbers, String promoCode){
  AppUser user = userRepo.findById(userId).orElseThrow();
  Show show = showRepo.findById(showId).orElseThrow();
  List<Seat> seats = seatRepo.findForUpdateByShowAndNumbers(showId, seatNumbers);
  if (seats.size() != seatNumbers.size()) throw new RuntimeException("Some seats not found");
  for (Seat s : seats){
   if (s.getStatus() != Seat.Status.AVAILABLE) throw new RuntimeException("Seat not available: "+s.getSeatNumber());
  }
  double amount = seats.size() * show.getPricePerSeat();
  Promo applied = null;
  boolean eligible = user.getBookingCount() > 5 || user.getTotalSpent() > 1500;
  if (promoCode != null && !promoCode.isBlank()){
   Promo p = promoRepo.findByCode(promoCode).orElseThrow();
   if (!p.isActive() || p.getExpiresAt().isBefore(java.time.LocalDate.now())) throw new RuntimeException("promo invalid");
   if (!eligible) throw new RuntimeException("not eligible");
   applied = p;
   if (p.getType() == Promo.Type.FLAT_250) amount = Math.max(0, amount - 250);
   else if (p.getType() == Promo.Type.FREE_SEAT){
    amount = amount - show.getPricePerSeat();
   }
  }
  for (Seat s: seats) s.setStatus(Seat.Status.BOOKED);
  seatRepo.saveAll(seats);
  Booking bk = new Booking();
  bk.setUser(user);bk.setShow(show);bk.setSeatNumbers(seatNumbers);bk.setAmount(amount);bk.setBookedAt(LocalDateTime.now());
  Booking saved = bookingRepo.save(bk);
  user.setBookingCount(user.getBookingCount()+1);
  user.setTotalSpent(user.getTotalSpent()+amount);
  userRepo.save(user);
  return saved;
 }
}
