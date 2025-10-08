package com.takeout.admin.service;

import com.takeout.admin.pojo.Admin;

public interface AdminService {
    
    /**
     * 管理员登录
     */
    Admin login(String username, String password);
    
    /**
     * 根据ID获取管理员信息
     */
    Admin getAdminById(Integer adminId);
    
    /**
     * 添加管理员
     */
    boolean addAdmin(Admin admin);
    
    /**
     * 更新管理员信息
     */
    boolean updateAdmin(Admin admin);
}