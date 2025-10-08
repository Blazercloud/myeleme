package com.takeout.business.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Business {
    private Integer businessId;
    private String password;
    private String businessName;
    private String businessAddress;
    private String businessExplain;
    private Double starPrice;
    private Double deliveryPrice;
    private Integer status;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}
