package com.examly.springapp.service;

import com.examly.springapp.model.NutritionEntry;
import com.examly.springapp.repository.NutritionEntryRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class NutritionService {

    private final NutritionEntryRepository nutritionEntryRepository;

    public NutritionService(NutritionEntryRepository nutritionEntryRepository) {
        this.nutritionEntryRepository = nutritionEntryRepository;
    }

    public List<NutritionEntry> getEntriesForUser(Long userId) {
        return nutritionEntryRepository.findByUserId(userId);
    }

    public List<NutritionEntry> getEntriesForUserOnDate(Long userId, LocalDate date) {
        return nutritionEntryRepository.findByUserIdAndDate(userId, date);
    }

    public int getDailyCalorieTotal(Long userId, LocalDate date) {
        return getEntriesForUserOnDate(userId, date).stream()
                .mapToInt(NutritionEntry::getCalories)
                .sum();
    }

    public NutritionEntry createEntry(NutritionEntry entry) {
        if (entry.getCalories() == null || entry.getCalories() < 0) {
            throw new IllegalArgumentException("Calories must be a non-negative number");
        }
        return nutritionEntryRepository.save(entry);
    }

    public NutritionEntry updateEntry(Long id, NutritionEntry updates) {
        NutritionEntry existing = nutritionEntryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Nutrition entry not found"));

        existing.setFoodItem(updates.getFoodItem());
        existing.setQuantity(updates.getQuantity());
        existing.setCalories(updates.getCalories());
        existing.setMacronutrients(updates.getMacronutrients());
        existing.setMealType(updates.getMealType());
        existing.setDate(updates.getDate());

        return nutritionEntryRepository.save(existing);
    }

    public void deleteEntry(Long id) {
        if (!nutritionEntryRepository.existsById(id)) {
            throw new IllegalArgumentException("Nutrition entry not found");
        }
        nutritionEntryRepository.deleteById(id);
    }
}
