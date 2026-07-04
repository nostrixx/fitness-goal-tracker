package com.examly.springapp.service;

import com.examly.springapp.model.FitnessGoal;
import com.examly.springapp.repository.FitnessGoalRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class FitnessGoalService {

    private final FitnessGoalRepository fitnessGoalRepository;

    public FitnessGoalService(FitnessGoalRepository fitnessGoalRepository) {
        this.fitnessGoalRepository = fitnessGoalRepository;
    }

    public List<FitnessGoal> getGoalsForUser(Long userId) {
        return fitnessGoalRepository.findByUserId(userId);
    }

    public FitnessGoal createGoal(FitnessGoal goal) {
        // Appendix E: target date must be a future date
        if (goal.getTargetDate() == null || !goal.getTargetDate().isAfter(LocalDate.now())) {
            throw new IllegalArgumentException("Goal target date must be a future date");
        }

        // Appendix E: max 10 active goals per user
        long activeCount = fitnessGoalRepository.countByUserIdAndStatus(
                goal.getUser().getId(), FitnessGoal.Status.ACTIVE);
        if (activeCount >= 10) {
            throw new IllegalStateException("Maximum of 10 active goals allowed per user");
        }

        if (goal.getStatus() == null) {
            goal.setStatus(FitnessGoal.Status.ACTIVE);
        }
        return fitnessGoalRepository.save(goal);
    }

    public FitnessGoal updateGoal(Long id, FitnessGoal updates) {
        FitnessGoal existing = fitnessGoalRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Goal not found"));

        existing.setGoalType(updates.getGoalType());
        existing.setTargetValue(updates.getTargetValue());
        existing.setCurrentValue(updates.getCurrentValue());
        existing.setTargetDate(updates.getTargetDate());
        existing.setStatus(updates.getStatus());
        existing.setPriority(updates.getPriority());

        return fitnessGoalRepository.save(existing);
    }

    public void deleteGoal(Long id) {
        if (!fitnessGoalRepository.existsById(id)) {
            throw new IllegalArgumentException("Goal not found");
        }
        fitnessGoalRepository.deleteById(id);
    }
}
