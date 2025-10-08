package com.takeout.admin.service.impl;

import com.takeout.admin.pojo.Admin;
import com.takeout.admin.service.AdminService;
import org.springframework.stereotype.Service;

@Service
public class AdminServiceImpl implements AdminService {
    
    @Override
    public Admin login(String username, String password) {
        // 模拟管理员登录验证
        if ("admin".equals(username) && "123456".equals(password)) {
            Admin admin = new Admin();
            admin.setAdminId(1);
            admin.setUsername("admin");
            admin.setRole("admin");
            return admin;
        }
        return null;
    }
    
    @Override
    public Admin getAdminById(Integer adminId) {
        // 模拟根据ID获取管理员信息
        if (adminId == 1) {
            Admin admin = new Admin();
            admin.setAdminId(1);
            admin.setUsername("admin");
            admin.setRole("admin");
            return admin;
        }
        return null;
    }
    
    @Override
    public boolean addAdmin(Admin admin) {
        // 模拟添加管理员
        return true;
    }
    
    @Override
    public boolean updateAdmin(Admin admin) {
        // 模拟更新管理员信息
        return true;
    }
}