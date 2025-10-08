package com.takeout.food.service.impl;

import com.takeout.food.pojo.Food;
import com.takeout.food.service.FoodService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FoodServiceImpl implements FoodService {
    
    // 模拟数据存储
    private List<Food> foodList = new ArrayList<>();
    private int foodIdCounter = 1;
    
    public FoodServiceImpl() {
        // 初始化一些测试数据
        Food food1 = new Food();
        food1.setFoodId(foodIdCounter++);
        food1.setBusinessId(10001);
        food1.setFoodName("韭菜鸡蛋饺子");
        food1.setPrice(new java.math.BigDecimal("28.0"));
        food1.setCategory("主食");
        food1.setDescription("新鲜韭菜配土鸡蛋,营养丰富");
        food1.setStatus(1);
        
        Food food2 = new Food();
        food2.setFoodId(foodIdCounter++);
        food2.setBusinessId(10001);
        food2.setFoodName("猪肉大葱饺子");
        food2.setPrice(new java.math.BigDecimal("32.0"));
        food2.setCategory("主食");
        food2.setDescription("精选猪肉配新鲜大葱,经典搭配");
        food2.setStatus(1);
        
        Food food3 = new Food();
        food3.setFoodId(foodIdCounter++);
        food3.setBusinessId(10002);
        food3.setFoodName("老北京炸酱面");
        food3.setPrice(new java.math.BigDecimal("18.0"));
        food3.setCategory("主食");
        food3.setDescription("传统老北京风味,面条劲道");
        food3.setStatus(1);
        
        foodList.add(food1);
        foodList.add(food2);
        foodList.add(food3);
    }
    
    @Override
    public List<Food> getFoodList(Integer businessId, int page, int size, String keyword) {
        List<Food> filteredList = foodList.stream()
            .filter(f -> f.getBusinessId().equals(businessId))
            .collect(Collectors.toList());
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            filteredList = filteredList.stream()
                .filter(f -> f.getFoodName().contains(keyword))
                .collect(Collectors.toList());
        }
        
        int start = (page - 1) * size;
        int end = Math.min(start + size, filteredList.size());
        
        if (start >= filteredList.size()) {
            return new ArrayList<>();
        }
        
        return filteredList.subList(start, end);
    }
    
    @Override
    public int getFoodCount(Integer businessId, String keyword) {
        List<Food> filteredList = foodList.stream()
            .filter(f -> f.getBusinessId().equals(businessId))
            .collect(Collectors.toList());
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            filteredList = filteredList.stream()
                .filter(f -> f.getFoodName().contains(keyword))
                .collect(Collectors.toList());
        }
        
        return filteredList.size();
    }
    
    @Override
    public boolean addFood(Food food) {
        try {
            food.setFoodId(foodIdCounter++);
            food.setStatus(1);
            foodList.add(food);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean updateFood(Food food) {
        try {
            for (int i = 0; i < foodList.size(); i++) {
                if (foodList.get(i).getFoodId().equals(food.getFoodId()) && 
                    foodList.get(i).getBusinessId().equals(food.getBusinessId())) {
                    foodList.set(i, food);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean deleteFood(Integer businessId, Integer foodId) {
        try {
            return foodList.removeIf(f -> 
                f.getFoodId().equals(foodId) && f.getBusinessId().equals(businessId));
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public Food getFoodById(Integer businessId, Integer foodId) {
        return foodList.stream()
            .filter(f -> f.getFoodId().equals(foodId) && f.getBusinessId().equals(businessId))
            .findFirst()
            .orElse(null);
    }
}