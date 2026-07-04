package com.examly.springapp.controller;

import com.examly.springapp.model.NutritionEntry;
import com.examly.springapp.service.NutritionService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/nutrition")
public class NutritionController {

    private final NutritionService nutritionService;

    public NutritionController(NutritionService nutritionService) {
        this.nutritionService = nutritionService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<NutritionEntry>> getEntriesForUser(@PathVariable Long userId) {
        return ResponseEntity.ok(nutritionService.getEntriesForUser(userId));
    }

    @GetMapping("/user/{userId}/date/{date}")
    public ResponseEntity<List<NutritionEntry>> getEntriesForUserOnDate(
            @PathVariable Long userId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(nutritionService.getEntriesForUserOnDate(userId, date));
    }

    @GetMapping("/user/{userId}/date/{date}/total-calories")
    public ResponseEntity<Integer> getDailyCalorieTotal(
            @PathVariable Long userId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(nutritionService.getDailyCalorieTotal(userId, date));
    }

    @PostMapping
    public ResponseEntity<?> createEntry(@RequestBody NutritionEntry entry) {
        try {
            return ResponseEntity.ok(nutritionService.createEntry(entry));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateEntry(@PathVariable Long id, @RequestBody NutritionEntry entry) {
        try {
            return ResponseEntity.ok(nutritionService.updateEntry(id, entry));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEntry(@PathVariable Long id) {
        try {
            nutritionService.deleteEntry(id);
            return ResponseEntity.ok("Nutrition entry deleted successfully");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
