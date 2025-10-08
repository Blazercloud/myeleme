package com.takeout.food.service;

import com.takeout.food.pojo.Food;
import java.util.List;

public interface FoodService {
    
    /**
     * 获取菜品列表
     */
    List<Food> getFoodList(Integer businessId, int page, int size, String keyword);
    
    /**
     * 获取菜品数量
     */
    int getFoodCount(Integer businessId, String keyword);
    
    /**
     * 添加菜品
     */
    boolean addFood(Food food);
    
    /**
     * 更新菜品信息
     */
    boolean updateFood(Food food);
    
    /**
     * 删除菜品
     */
    boolean deleteFood(Integer businessId, Integer foodId);
    
    /**
     * 根据ID获取菜品信息
     */
    Food getFoodById(Integer businessId, Integer foodId);
}