package com.examly.springapp.repository;

import com.examly.springapp.model.NutritionEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface NutritionEntryRepository extends JpaRepository<NutritionEntry, Long> {
    List<NutritionEntry> findByUserId(Long userId);
    List<NutritionEntry> findByUserIdAndDate(Long userId, LocalDate date);
}
