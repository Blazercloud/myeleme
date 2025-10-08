package com.takeout.admin.pojo;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class Admin {
    private Integer adminId;
    private String username;
    private String password;
    private String role;
    private LocalDateTime createdTime;
    private LocalDateTime updatedTime;
}