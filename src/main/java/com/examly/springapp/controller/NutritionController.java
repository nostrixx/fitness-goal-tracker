package com.examly.springapp.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.NutritionEntry;
import com.examly.springapp.service.NutritionService;

import jakarta.validation.Valid;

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
    public ResponseEntity<NutritionEntry> createEntry(@Valid @RequestBody NutritionEntry entry) {
        return ResponseEntity.ok(nutritionService.createEntry(entry));
    }

    @PutMapping("/{id}")
    public ResponseEntity<NutritionEntry> updateEntry(@PathVariable Long id, @RequestBody NutritionEntry entry) {
        return ResponseEntity.ok(nutritionService.updateEntry(id, entry));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteEntry(@PathVariable Long id) {
        nutritionService.deleteEntry(id);
        return ResponseEntity.ok("Nutrition entry deleted successfully");
    }
}
