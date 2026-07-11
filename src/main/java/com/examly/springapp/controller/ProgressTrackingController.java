package com.examly.springapp.controller;

import com.examly.springapp.model.ProgressTracking;
import com.examly.springapp.service.ProgressTrackingService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/progress")
public class ProgressTrackingController {

    private final ProgressTrackingService progressTrackingService;

    public ProgressTrackingController(ProgressTrackingService progressTrackingService) {
        this.progressTrackingService = progressTrackingService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<ProgressTracking>> getProgressForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(progressTrackingService.getProgressForUser(userId));
    }

    @GetMapping("/goal/{goalId}")
    public ResponseEntity<List<ProgressTracking>> getProgressForGoal(@PathVariable Long goalId) {
        return ResponseEntity.ok(progressTrackingService.getProgressForGoal(goalId));
    }

    @PostMapping
    public ResponseEntity<ProgressTracking> createProgress(@RequestBody ProgressTracking progress) {
        return ResponseEntity.ok(progressTrackingService.createProgress(progress));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProgressTracking> updateProgress(@PathVariable Long id, @RequestBody ProgressTracking progress) {
        return ResponseEntity.ok(progressTrackingService.updateProgress(id, progress));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProgress(@PathVariable Long id) {
        progressTrackingService.deleteProgress(id);
        return ResponseEntity.ok("Progress entry deleted successfully");
    }
}
