package com.example.protest.DTO;

import lombok.Data;

// 用于封装统计结果的DTO
@Data
public class UserTypeCountDTO {
    private String userType;
    private Integer count;

    public UserTypeCountDTO() {

    }
    public UserTypeCountDTO(String userType, Integer count) {//lombok方法的getset只支持单个变量的
        this.userType = userType;
        this.count = count;
    }
}
