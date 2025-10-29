package com.w.moviebooking;

import com.dw.w.model.*;
import com.dw.w.repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;

@Component
public class DataLoader implements CommandLineRunner {
 private final MovieRepository movieRepo;
 private final ShowRepository showRepo;
 private final SeatRepository seatRepo;
 private final PromoRepository promoRepo;
 private final com.dw.w.repo.UserRepository userRepo;
 public DataLoader(MovieRepository m, ShowRepository s, SeatRepository seatRepo, PromoRepository p, com.dw.w.repo.UserRepository u){
  this.movieRepo=m;this.showRepo=s;this.seatRepo=seatRepo;this.promoRepo=p;this.userRepo=u;
 }
 @Override
 public void run(String... args) throws Exception {
  AppUser admin = new AppUser(null,"admin","$2a$10$7Qy6s6xk1eEwYp7.6G6K6e",List.of("ADMIN"),0,0);
  userRepo.save(admin);
  Movie mv = movieRepo.save(new Movie(null,"Avengers","Action"));
  Show sh = new Show();
  sh.setMovie(mv);
  sh.setStartTime(LocalDateTime.now().plusDays(1));
  sh.setPricePerSeat(500);
  showRepo.save(sh);
  for (int i=1;i<=20;i++){
   Seat s = new Seat();
   s.setSeatNumber("A"+i);
   s.setStatus(Seat.Status.AVAILABLE);
   s.setShow(sh);
   seatRepo.save(s);
  }
  Promo p = new Promo(null,"FREE1",Promo.Type.FREE_SEAT,LocalDate.now().plusDays(30),true);
  Promo p2 = new Promo(null,"FLAT250",Promo.Type.FLAT_250,LocalDate.now().plusDays(30),true);
  promoRepo.save(p);promoRepo.save(p2);
 }
}
