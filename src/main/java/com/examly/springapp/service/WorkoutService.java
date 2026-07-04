package com.examly.springapp.service;

import com.examly.springapp.model.Workout;
import com.examly.springapp.model.WorkoutExercise;
import com.examly.springapp.repository.WorkoutRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {

    private final WorkoutRepository workoutRepository;

    public WorkoutService(WorkoutRepository workoutRepository) {
        this.workoutRepository = workoutRepository;
    }

    public List<Workout> getWorkoutsForUser(Long userId) {
        return workoutRepository.findByUserId(userId);
    }

    public Workout createWorkout(Workout workout) {
        if (workout.getExercises() != null) {
            for (WorkoutExercise we : workout.getExercises()) {
                we.setWorkout(workout);
            }
        }
        return workoutRepository.save(workout);
    }

    public Workout updateWorkout(Long id, Workout updates) {
        Workout existing = workoutRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workout not found"));

        existing.setWorkoutName(updates.getWorkoutName());
        existing.setDuration(updates.getDuration());
        existing.setCaloriesBurned(updates.getCaloriesBurned());
        existing.setDate(updates.getDate());
        existing.setNotes(updates.getNotes());

        return workoutRepository.save(existing);
    }

    public void deleteWorkout(Long id) {
        if (!workoutRepository.existsById(id)) {
            throw new IllegalArgumentException("Workout not found");
        }
        workoutRepository.deleteById(id);
    }
}
