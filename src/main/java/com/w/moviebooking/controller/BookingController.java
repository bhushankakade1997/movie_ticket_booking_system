package com.w.moviebooking.controller;

import com.dw.w.model.Booking;
import com.dw.w.service.BookingService;
import com.dw.w.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/book")
public class BookingController {
 private final BookingService bookingService;
 private final AuthService auth;
 public BookingController(BookingService b, AuthService a){this.bookingService=b;this.auth=a;}
 @PostMapping
 public ResponseEntity<?> book(@RequestHeader("X-USER") Long userId, @RequestBody Map<String,Object> r){
  Long showId = Long.valueOf(String.valueOf(r.get("showId")));
  List<String> seats = (List<String>) r.get("seatNumbers");
  String promo = (String) r.getOrDefault("promo", null);
  Booking bk = bookingService.book(userId, showId, seats, promo);
  return ResponseEntity.ok(bk);
 }
}
