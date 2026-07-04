package com.examly.springapp.repository;

import com.examly.springapp.model.Exercise;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ExerciseRepository extends JpaRepository<Exercise, Long> {
    List<Exercise> findByCategoryIgnoreCase(String category);
    List<Exercise> findByNameContainingIgnoreCase(String name);
}
