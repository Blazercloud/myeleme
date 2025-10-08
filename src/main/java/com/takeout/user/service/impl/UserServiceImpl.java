package com.takeout.user.service.impl;

import com.takeout.user.pojo.User;
import com.takeout.user.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    @Override
    public User login(String account, String password) {
        return null;
    }

    @Override
    public int register(User user) {
        return 0;
    }
}