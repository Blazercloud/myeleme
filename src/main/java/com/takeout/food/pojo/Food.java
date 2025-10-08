package com.takeout.food.pojo;

import lombok.Data;
import java.time.LocalDateTime;
import java.math.BigDecimal;

@Data
public class Food {
    private Integer foodId;
    private Integer businessId;
    private String foodName;
    private BigDecimal price;
    private String description;
    private String imageUrl;
    private String category;
    private Integer status;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}