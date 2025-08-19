package com.example.protest.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.protest.entity.User;
import com.example.protest.service.UserService;
import com.example.protest.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;  // 导入注解
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired  // 添加注入注解
    private UserMapper usermapper;

    @Override
    public User login(String username, String password) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username)
                .eq("password", password);  // 补充密码校验条件
        return usermapper.selectOne(queryWrapper);
    }

}