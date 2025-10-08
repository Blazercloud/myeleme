package com.takeout.business.service;

import com.takeout.business.pojo.Business;
import java.util.List;

public interface BusinessService {
    
    /**
     * 商家登录
     */
    Business login(String businessName, String password);
    
    /**
     * 商家注册
     */
    boolean register(Business business);
    
    /**
     * 获取商家列表
     */
    List<Business> getBusinessList(int page, int size, String keyword);
    
    /**
     * 获取商家数量
     */
    int getBusinessCount(String keyword);
    
    /**
     * 添加商家
     */
    boolean addBusiness(Business business);
    
    /**
     * 更新商家信息
     */
    boolean updateBusiness(Business business);
    
    /**
     * 删除商家
     */
    boolean deleteBusiness(Integer businessId);
    
    /**
     * 根据ID获取商家信息
     */
    Business getBusinessById(Integer businessId);
    
    /**
     * 获取所有商家（用于测试）
     */
    List<Business> findAll();
}