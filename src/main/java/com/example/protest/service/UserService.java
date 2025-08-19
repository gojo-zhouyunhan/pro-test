package com.example.protest.service;


import com.baomidou.mybatisplus.extension.service.IService;
import com.example.protest.entity.User;

/**
* @author 17984
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-08-12 15:39:57
*/
public interface UserService extends IService<User> {

public User login(String username, String password);
}
