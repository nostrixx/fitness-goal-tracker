package com.examly.springapp.controller;

import com.examly.springapp.model.FitnessGoal;
import com.examly.springapp.service.FitnessGoalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/goals")
public class FitnessGoalController {

    private final FitnessGoalService fitnessGoalService;

    public FitnessGoalController(FitnessGoalService fitnessGoalService) {
        this.fitnessGoalService = fitnessGoalService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<FitnessGoal>> getGoalsForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(fitnessGoalService.getGoalsForUser(userId));
    }

    @PostMapping
    public ResponseEntity<?> createGoal(@RequestBody FitnessGoal goal) {
        try {
            return ResponseEntity.ok(fitnessGoalService.createGoal(goal));
        } catch (IllegalArgumentException | IllegalStateException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateGoal(@PathVariable Long id, @RequestBody FitnessGoal goal) {
        try {
            return ResponseEntity.ok(fitnessGoalService.updateGoal(id, goal));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGoal(@PathVariable Long id) {
        try {
            fitnessGoalService.deleteGoal(id);
            return ResponseEntity.ok("Goal deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
