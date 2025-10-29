package com.w.moviebooking.service;

import com.dw.w.model.AppUser;
import com.dw.w.repo.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class AuthService {
 private final UserRepository userRepository;
 private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
 @Value("${jwt.secret}")
 private String jwtSecret;
 public AuthService(UserRepository repo) { this.userRepository = repo; }
 public AppUser register(String username, String password, List<String> roles) {
  if (userRepository.findByUsername(username).isPresent()) throw new RuntimeException("exists");
  AppUser u = new AppUser();
  u.setUsername(username);
  u.setPassword(encoder.encode(password));
  u.setRoles(roles);
  u.setBookingCount(0);
  u.setTotalSpent(0.0);
  return userRepository.save(u);
 }
 public String login(String username, String password) {
  AppUser u = userRepository.findByUsername(username).orElseThrow();
  if (!encoder.matches(password, u.getPassword())) throw new RuntimeException("bad");
  Map<String,Object> claims = new HashMap<>();
  claims.put("roles", u.getRoles());
  return Jwts.builder().setClaims(claims).setSubject(u.getUsername()).setId(String.valueOf(u.getId()))
   .signWith(SignatureAlgorithm.HS256, jwtSecret.getBytes()).compact();
 }
 public AppUser findByUsername(String u) { return userRepository.findByUsername(u).orElseThrow(); }
 public Optional<AppUser> findById(Long id){return userRepository.findById(id);}
}
