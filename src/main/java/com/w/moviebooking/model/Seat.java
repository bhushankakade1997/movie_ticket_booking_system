package com.w.moviebooking.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String seatNumber;
 @Enumerated(EnumType.STRING)
 private Status status;
 @ManyToOne
 private Show show;
 @Version
 private Long version;
 public static enum Status { AVAILABLE, BOOKED }
}
