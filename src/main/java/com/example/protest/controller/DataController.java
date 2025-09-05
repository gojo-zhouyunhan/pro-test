package com.example.protest.controller;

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

    @GetMapping("/calcu")
    public Result<List<UserTypeCountDTO>> calcu() {
        List<UserTypeCountDTO> userlist=userService.countByUserType();

        return Result.success(userlist,"List<UserTypeCountDTO> 成功");
    }
}
