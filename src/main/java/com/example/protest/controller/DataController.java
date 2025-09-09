package com.example.protest.controller;

import com.example.protest.DTO.CreateTimeUserCountDTO;
import com.example.protest.DTO.UserTypeCountDTO;
import com.example.protest.Result;
import com.example.protest.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pro-test")
public class DataController {
    @Autowired
    private UserService userService;

    @GetMapping("/calcu")//统计每个类型的用户数量
    public Result<List<UserTypeCountDTO>> calcu() {
        List<UserTypeCountDTO> userlist=userService.countByUserType();

        return Result.success(userlist,"List<UserTypeCountDTO> 成功");
    }

    @GetMapping("/addusers")//统计每日新增的用户，也就是靠创建时间分列用户
    public Result<List<CreateTimeUserCountDTO>> addsusers() {
        List<CreateTimeUserCountDTO> userlist=userService.countByCreatedAt();
        return Result.success(userlist," List<CreateTimeUserCountDTO>成功");
    }
}
