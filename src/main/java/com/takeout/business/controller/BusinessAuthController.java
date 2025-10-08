package com.takeout.business.controller;

import com.takeout.business.pojo.Business;
import com.takeout.business.service.BusinessService;
import com.takeout.common.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/business")
public class BusinessAuthController {
    
    @Autowired
    private BusinessService businessService;
    
    /**
     * 商家登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody Map<String, String> loginData) {
        String businessName = loginData.get("businessName");
        String password = loginData.get("password");
        
        try {
            Business business = businessService.login(businessName, password);
            if (business != null) {
                // 在实际项目中应该生成JWT token
                String token = "business_token_" + System.currentTimeMillis();
                Map<String, Object> data = new HashMap<>();
                data.put("token", token);
                data.put("businessInfo", business);
                return Result.success("登录成功", data);
            } else {
                return Result.error("商家名称或密码错误");
            }
        } catch (Exception e) {
            return Result.error("登录失败：" + e.getMessage());
        }
    }
    
    /**
     * 商家注册
     */
    @PostMapping("/register")
    public Result register(@RequestBody Business business) {
        try {
            boolean success = businessService.register(business);
            if (success) {
                return Result.success("注册成功");
            } else {
                return Result.error("注册失败");
            }
        } catch (Exception e) {
            return Result.error("注册失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取商家详情
     */
    @GetMapping("/detail/{businessId}")
    public Result getBusinessDetail(@PathVariable Integer businessId) {
        try {
            Business business = businessService.getBusinessById(businessId);
            if (business != null) {
                return Result.success("获取成功", business);
            } else {
                return Result.error("商家不存在");
            }
        } catch (Exception e) {
            return Result.error("获取商家详情失败：" + e.getMessage());
        }
    }
}