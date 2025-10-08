package com.takeout.food.controller;

import com.takeout.food.pojo.Food;
import com.takeout.food.service.FoodService;
import com.takeout.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/business/{businessId}/food")
public class FoodController {
    
    @Autowired
    private FoodService foodService;
    
    /**
     * 获取菜品列表
     */
    @GetMapping("/list")
    public Result getFoodList(
            @PathVariable Integer businessId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        try {
            List<Food> foodList = foodService.getFoodList(businessId, page, size, keyword);
            int total = foodService.getFoodCount(businessId, keyword);
            
            Map<String, Object> data = new HashMap<>();
            data.put("list", foodList);
            data.put("total", total);
            data.put("page", page);
            data.put("size", size);
            return Result.success("获取成功", data);
        } catch (Exception e) {
            return Result.error("获取菜品列表失败：" + e.getMessage());
        }
    }
    
    /**
     * 添加菜品
     */
    @PostMapping("/add")
    public Result addFood(@PathVariable Integer businessId, @RequestBody Food food) {
        try {
            food.setBusinessId(businessId);
            boolean success = foodService.addFood(food);
            if (success) {
                return Result.success("添加菜品成功");
            } else {
                return Result.error("添加菜品失败");
            }
        } catch (Exception e) {
            return Result.error("添加菜品失败：" + e.getMessage());
        }
    }
    
    /**
     * 编辑菜品
     */
    @PutMapping("/update/{foodId}")
    public Result updateFood(@PathVariable Integer businessId, 
                            @PathVariable Integer foodId, 
                            @RequestBody Food food) {
        try {
            food.setFoodId(foodId);
            food.setBusinessId(businessId);
            boolean success = foodService.updateFood(food);
            if (success) {
                return Result.success("编辑菜品成功");
            } else {
                return Result.error("编辑菜品失败");
            }
        } catch (Exception e) {
            return Result.error("编辑菜品失败：" + e.getMessage());
        }
    }
    
    /**
     * 删除菜品
     */
    @DeleteMapping("/delete/{foodId}")
    public Result deleteFood(@PathVariable Integer businessId, @PathVariable Integer foodId) {
        try {
            boolean success = foodService.deleteFood(businessId, foodId);
            if (success) {
                return Result.success("删除菜品成功");
            } else {
                return Result.error("删除菜品失败");
            }
        } catch (Exception e) {
            return Result.error("删除菜品失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取菜品详情
     */
    @GetMapping("/detail/{foodId}")
    public Result getFoodDetail(@PathVariable Integer businessId, @PathVariable Integer foodId) {
        try {
            Food food = foodService.getFoodById(businessId, foodId);
            if (food != null) {
                return Result.success("获取成功", food);
            } else {
                return Result.error("菜品不存在");
            }
        } catch (Exception e) {
            return Result.error("获取菜品详情失败：" + e.getMessage());
        }
    }
}