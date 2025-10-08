package com.takeout.user.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class User {
    private Integer userId;
    private String account;
    private String password;
    private String name;
    private String sex;
    private String address;
    private String phone;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}
