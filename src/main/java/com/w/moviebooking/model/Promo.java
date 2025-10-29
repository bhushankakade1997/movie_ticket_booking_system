package com.w.moviebooking.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Promo {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String code;
 @Enumerated(EnumType.STRING)
 private Type type;
 private LocalDate expiresAt;
 private boolean active;
 public static enum Type { FREE_SEAT, FLAT_250 }
}
