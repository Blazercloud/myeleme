package com.takeout.admin.controller;

import com.takeout.admin.pojo.Admin;
import com.takeout.business.pojo.Business;
import com.takeout.common.Result;
import com.takeout.admin.service.AdminService;
import com.takeout.business.service.BusinessService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    @Autowired
    private BusinessService businessService;
    
    /**
     * 管理员登录
     */
    @PostMapping("/login")
    public Result login(@RequestBody Map<String, String> loginData) {
        String username = loginData.get("username");
        String password = loginData.get("password");
        
        try {
            Admin admin = adminService.login(username, password);
            if (admin != null) {
                // 在实际项目中应该生成JWT token
                String token = "admin_token_" + System.currentTimeMillis();
                Map<String, Object> data = new HashMap<>();
                data.put("token", token);
                data.put("adminInfo", admin);
                return Result.success("登录成功", data);
            } else {
                return Result.error("用户名或密码错误");
            }
        } catch (Exception e) {
            return Result.error("登录失败：" + e.getMessage());
        }
    }
    
    /**
     * 获取商家列表
     */
    @GetMapping("/business/list")
    public Result getBusinessList(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String keyword) {
        try {
            List<Business> businessList = businessService.getBusinessList(page, size, keyword);
            int total = businessService.getBusinessCount(keyword);
            
            Map<String, Object> data = new HashMap<>();
            data.put("list", businessList);
            data.put("total", total);
            data.put("page", page);
            data.put("size", size);
            return Result.success("获取成功", data);
        } catch (Exception e) {
            return Result.error("获取商家列表失败：" + e.getMessage());
        }
    }
    
    /**
     * 添加商家
     */
    @PostMapping("/business/add")
    public Result addBusiness(@RequestBody Business business) {
        try {
            boolean success = businessService.addBusiness(business);
            if (success) {
                return Result.success("添加商家成功");
            } else {
                return Result.error("添加商家失败");
            }
        } catch (Exception e) {
            return Result.error("添加商家失败：" + e.getMessage());
        }
    }
    
    /**
     * 编辑商家
     */
    @PutMapping("/business/update")
    public Result updateBusiness(@RequestBody Business business) {
        try {
            boolean success = businessService.updateBusiness(business);
            if (success) {
                return Result.success("编辑商家成功");
            } else {
                return Result.error("编辑商家失败");
            }
        } catch (Exception e) {
            return Result.error("编辑商家失败：" + e.getMessage());
        }
    }
    
    /**
     * 删除商家
     */
    @DeleteMapping("/business/delete/{businessId}")
    public Result deleteBusiness(@PathVariable Integer businessId) {
        try {
            boolean success = businessService.deleteBusiness(businessId);
            if (success) {
                return Result.success("删除商家成功");
            } else {
                return Result.error("删除商家失败");
            }
        } catch (Exception e) {
            return Result.error("删除商家失败：" + e.getMessage());
        }
    }
}