package com.takeout.user.controller;

import com.takeout.common.Result;
import com.takeout.user.pojo.User;
import com.takeout.user.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @RequestMapping("/login")
    public Result<User> login(@RequestParam String account, @RequestParam String password) {
        User user= userService.login(account,password);
        if (user!=null){
            return Result.success(user);
        }
        return Result.error("账号或密码错误");
    }
    @RequestMapping("/register")
    public Result<String> register(User user) {
        int rows= userService.register(user);
        return rows>0?Result.success("注册成功"):Result.error("注册失败");
    }
}
