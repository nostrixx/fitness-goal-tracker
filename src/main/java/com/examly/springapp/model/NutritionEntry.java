package com.examly.springapp.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "nutrition_entries")
public class NutritionEntry {

    public enum MealType {
        BREAKFAST, LUNCH, DINNER, SNACK
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @NotBlank(message = "Food item is required")
    @Column(name = "food_item", nullable = false)
    private String foodItem;

    private Double quantity;

    @NotNull(message = "Calories is required")
    @Column(nullable = false)
    private Integer calories;

    @Column(name = "macronutrients")
    private String macronutrients; // e.g. "protein:20g,carbs:30g,fat:10g"

    @Enumerated(EnumType.STRING)
    @Column(name = "meal_type")
    private MealType mealType;

    @NotNull(message = "Date is required")
    @Column(nullable = false)
    private LocalDate date;

    public NutritionEntry() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getFoodItem() { return foodItem; }
    public void setFoodItem(String foodItem) { this.foodItem = foodItem; }

    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }

    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }

    public String getMacronutrients() { return macronutrients; }
    public void setMacronutrients(String macronutrients) { this.macronutrients = macronutrients; }

    public MealType getMealType() { return mealType; }
    public void setMealType(MealType mealType) { this.mealType = mealType; }

    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
}
