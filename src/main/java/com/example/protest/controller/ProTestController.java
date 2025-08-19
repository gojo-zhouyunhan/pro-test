package com.example.protest.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.protest.Result;
import com.example.protest.mapper.UserMapper;
import com.example.protest.service.UserService;
import com.example.protest.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pro-test")
public class ProTestController {

    @Autowired
    private UserService userService;  // 修正命名规范

    // 如果不需要使用UserMapper，可以删除下面这行
    // @Autowired
    // private UserMapper userMapper;

    @PostMapping("/login")
    public Result login(@RequestBody User user, HttpSession session) {
        User user1 = userService.login(user.getUsername(), user.getPassword());
        if (user1 != null) {
            session.setAttribute("user", user1);
            return Result.success(user1, "登录成功");
        } else {
            return Result.error("登录失败");
        }
    }
}