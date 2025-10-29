package com.w.moviebooking.repo;

import com.dw.w.model.Promo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface PromoRepository extends JpaRepository<Promo, Long> {
 Optional<Promo> findByCode(String code);
}