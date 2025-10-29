package com.w.moviebooking.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AppUser {
 @Id
 @GeneratedValue(strategy = GenerationType.IDENTITY)
 private Long id;
 private String username;
 private String password;
 @ElementCollection(fetch = FetchType.EAGER)
 private List<String> roles;
 private double totalSpent;
 private int bookingCount;
}
