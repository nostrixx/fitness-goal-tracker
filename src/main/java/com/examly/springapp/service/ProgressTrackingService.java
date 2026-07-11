package com.examly.springapp.service;

import com.examly.springapp.model.ProgressTracking;
import com.examly.springapp.repository.ProgressTrackingRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ProgressTrackingService {

    private final ProgressTrackingRepository progressTrackingRepository;

    // Appendix E: progress entries can't be edited more than 48 hours after creation
    private static final long EDIT_WINDOW_HOURS = 48;

    public ProgressTrackingService(ProgressTrackingRepository progressTrackingRepository) {
        this.progressTrackingRepository = progressTrackingRepository;
    }

    public List<ProgressTracking> getProgressForUser(Long userId) {
        return progressTrackingRepository.findByUserId(userId);
    }

    public List<ProgressTracking> getProgressForGoal(Long goalId) {
        return progressTrackingRepository.findByGoalId(goalId);
    }

    public ProgressTracking createProgress(ProgressTracking progress) {
        if (progress.getDate() == null) {
            progress.setDate(LocalDate.now());
        }
        progress.setCreatedDate(LocalDateTime.now());
        return progressTrackingRepository.save(progress);
    }

    public ProgressTracking updateProgress(Long id, ProgressTracking updates) {
        ProgressTracking existing = progressTrackingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Progress entry not found"));

        long hoursSinceCreation = ChronoUnit.HOURS.between(existing.getCreatedDate(), LocalDateTime.now());
        if (hoursSinceCreation > EDIT_WINDOW_HOURS) {
            throw new IllegalStateException("Progress entries can only be edited within 48 hours of creation");
        }

        existing.setMetricType(updates.getMetricType());
        existing.setValue(updates.getValue());
        existing.setNotes(updates.getNotes());

        return progressTrackingRepository.save(existing);
    }

    public void deleteProgress(Long id) {
        if (!progressTrackingRepository.existsById(id)) {
            throw new IllegalArgumentException("Progress entry not found");
        }
        progressTrackingRepository.deleteById(id);
    }
}
