package com.w.moviebooking.repo;

import com.dw.w.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<AppUser, Long> {
 Optional<AppUser> findByUsername(String username);
}