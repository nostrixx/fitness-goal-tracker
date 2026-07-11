package com.examly.springapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.FitnessGoal;
import com.examly.springapp.service.FitnessGoalService;

import jakarta.validation.Valid;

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
    public ResponseEntity<FitnessGoal> createGoal(@Valid @RequestBody FitnessGoal goal) {
        return ResponseEntity.ok(fitnessGoalService.createGoal(goal));
    }

    @PutMapping("/{id}")
    public ResponseEntity<FitnessGoal> updateGoal(@PathVariable Long id, @RequestBody FitnessGoal goal) {
        return ResponseEntity.ok(fitnessGoalService.updateGoal(id, goal));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteGoal(@PathVariable Long id) {
        fitnessGoalService.deleteGoal(id);
        return ResponseEntity.ok("Goal deleted successfully");
    }
}
