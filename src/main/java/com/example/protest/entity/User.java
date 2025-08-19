package com.example.protest.entity;

import lombok.Data;

@Data
public class User {
    private Integer id;
   private String username;
    private Integer status;
    private String createdAt;
    private String password;
    private String updatedAt;

}
