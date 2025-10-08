package com.takeout.business.service.impl;

import com.takeout.business.pojo.Business;
import com.takeout.business.service.BusinessService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BusinessServiceImpl implements BusinessService {
    
    // 模拟数据存储
    private List<Business> businessList = new ArrayList<>();
    private int businessIdCounter = 1;
    
    public BusinessServiceImpl() {
        // 初始化一些测试数据
        Business business1 = new Business();
        business1.setBusinessId(10001);
        business1.setBusinessName("肯德基");
        business1.setPassword("123456");
        business1.setBusinessAddress("北京市朝阳区");
        business1.setBusinessExplain("全球知名快餐连锁品牌");
        business1.setStarPrice(20.0);
        business1.setDeliveryPrice(5.0);
        business1.setStatus(1);
        
        Business business2 = new Business();
        business2.setBusinessId(10002);
        business2.setBusinessName("老北京炸酱面");
        business2.setPassword("123456");
        business2.setBusinessAddress("大连市中山区友好广场");
        business2.setBusinessExplain("正宗老北京炸酱面,传统工艺制作");
        business2.setStarPrice(15.0);
        business2.setDeliveryPrice(4.0);
        business2.setStatus(1);
        
        Business business3 = new Business();
        business3.setBusinessId(10003);
        business3.setBusinessName("川味小厨");
        business3.setPassword("123456");
        business3.setBusinessAddress("大连市沙河口区西安路");
        business3.setBusinessExplain("正宗川菜,麻辣鲜香,回味无穷");
        business3.setStarPrice(25.0);
        business3.setDeliveryPrice(6.0);
        business3.setStatus(1);
        
        businessList.add(business1);
        businessList.add(business2);
        businessList.add(business3);
    }
    
    @Override
    public Business login(String businessName, String password) {
        return businessList.stream()
            .filter(b -> b.getBusinessName().equals(businessName) && b.getPassword().equals(password))
            .findFirst()
            .orElse(null);
    }
    
    @Override
    public boolean register(Business business) {
        try {
            business.setBusinessId(businessIdCounter++);
            business.setStatus(1);
            businessList.add(business);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public List<Business> getBusinessList(int page, int size, String keyword) {
        List<Business> filteredList = businessList;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            filteredList = businessList.stream()
                .filter(b -> b.getBusinessName().contains(keyword))
                .collect(Collectors.toList());
        }
        
        int start = (page - 1) * size;
        int end = Math.min(start + size, filteredList.size());
        
        if (start >= filteredList.size()) {
            return new ArrayList<>();
        }
        
        return filteredList.subList(start, end);
    }
    
    @Override
    public int getBusinessCount(String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return (int) businessList.stream()
                .filter(b -> b.getBusinessName().contains(keyword))
                .count();
        }
        return businessList.size();
    }
    
    @Override
    public boolean addBusiness(Business business) {
        try {
            business.setBusinessId(businessIdCounter++);
            business.setStatus(1);
            businessList.add(business);
            return true;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean updateBusiness(Business business) {
        try {
            for (int i = 0; i < businessList.size(); i++) {
                if (businessList.get(i).getBusinessId().equals(business.getBusinessId())) {
                    businessList.set(i, business);
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public boolean deleteBusiness(Integer businessId) {
        try {
            return businessList.removeIf(b -> b.getBusinessId().equals(businessId));
        } catch (Exception e) {
            return false;
        }
    }
    
    @Override
    public Business getBusinessById(Integer businessId) {
        return businessList.stream()
            .filter(b -> b.getBusinessId().equals(businessId))
            .findFirst()
            .orElse(null);
    }
    
    @Override
    public List<Business> findAll() {
        return new ArrayList<>(businessList);
    }
}