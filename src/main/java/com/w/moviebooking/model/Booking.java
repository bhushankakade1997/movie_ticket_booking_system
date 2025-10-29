package com.w.moviebooking.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 @ManyToOne
 private AppUser user;
 @ManyToOne
 private Show show;
 @ElementCollection
 private List<String> seatNumbers;
 private double amount;
 private LocalDateTime bookedAt;
}
