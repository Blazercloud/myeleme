package com.takeout.user.service;

import com.takeout.user.pojo.User;

public interface UserService {
    User login(String account, String password);
    int register(User user);
}
