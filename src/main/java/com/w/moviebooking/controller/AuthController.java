package com.w.moviebooking.controller;

import com.dw.w.model.AppUser;
import com.dw.w.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 private final AuthService auth;
 public AuthController(AuthService a){this.auth=a;}
 @PostMapping("/register")
 public ResponseEntity<?> reg(@RequestBody Map<String,String> r){
  AppUser u = auth.register(r.get("username"), r.get("password"), List.of("CUSTOMER"));
  return ResponseEntity.ok(Map.of("id", u.getId()));
 }
 @PostMapping("/login")
 public ResponseEntity<?> login(@RequestBody Map<String,String> r){
  String token = auth.login(r.get("username"), r.get("password"));
  return ResponseEntity.ok(Map.of("token", token));
 }
}
