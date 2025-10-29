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
public class Show {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 @ManyToOne
 private Movie movie;
 private LocalDateTime startTime;
 private double pricePerSeat;
 @OneToMany(mappedBy = "show", cascade = CascadeType.ALL, orphanRemoval = true)
 private java.util.List<Seat> seats;
}
