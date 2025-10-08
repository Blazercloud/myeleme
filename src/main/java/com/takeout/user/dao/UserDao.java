package com.takeout.user.dao;

import com.takeout.user.pojo.User;
import org.apache.ibatis.annotations.Param;

public interface UserDao {
    User login(@Param("account") String account,
               @Param("password") String password);
    int register(User user);
}
