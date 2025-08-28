package com.example.protest.entity;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    private Integer id;
   private String username;
   private String password;
    private Integer status;
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

}
