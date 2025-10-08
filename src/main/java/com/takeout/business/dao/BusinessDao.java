package com.takeout.business.dao;

import com.takeout.business.pojo.Business;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface BusinessDao {
    Business login(@Param("account") String account, @Param("password") String password);
    int addBusiness(Business business);
    int updateBusiness(Business business);
    int deleteBusiness(Long businessId);
    Business findById(Long businessId);
    List<Business> findAll();
}
