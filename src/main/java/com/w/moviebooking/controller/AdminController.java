package com.w.moviebooking.controller;

import com.dw.w.model.*;
import com.dw.w.service.AdminService;
import com.dw.w.repo.SeatRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
 private final AdminService admin;
 private final SeatRepository seatRepo;
 public AdminController(AdminService a, SeatRepository s){this.admin=a;this.seatRepo=s;}
 @PostMapping("/movie")
 public ResponseEntity<?> addMovie(@RequestBody Movie m){ return ResponseEntity.ok(admin.addMovie(m)); }
 @GetMapping("/movies")
 public ResponseEntity<?> movies(){ return ResponseEntity.ok(admin.allMovies()); }
 @PostMapping("/show")
 public ResponseEntity<?> addShow(@RequestBody Show s){ return ResponseEntity.ok(admin.addShow(s)); }
 @PostMapping("/show/{showId}/seats")
 public ResponseEntity<?> createSeats(@PathVariable Long showId, @RequestBody List<String> seatNumbers){
  Show show = admin.allShows().stream().filter(x->x.getId().equals(showId)).findFirst().orElseThrow();
  for (String sn: seatNumbers){
   Seat seat = new Seat();
   seat.setSeatNumber(sn);
   seat.setStatus(Seat.Status.AVAILABLE);
   seat.setShow(show);
   seatRepo.save(seat);
  }
  return ResponseEntity.ok("ok");
 }
}
