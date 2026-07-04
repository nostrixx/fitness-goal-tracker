package com.examly.springapp.repository;

import com.examly.springapp.model.ProgressTracking;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProgressTrackingRepository extends JpaRepository<ProgressTracking, Long> {
    List<ProgressTracking> findByUserId(Long userId);
    List<ProgressTracking> findByGoalId(Long goalId);
}
