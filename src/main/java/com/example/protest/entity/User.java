package com.example.protest.entity;

import lombok.Data;

@Data
public class User {
    private Integer id;
   private String username;
   private String password;
    private Integer status;
    private String created_at;

    private String updated_at;

}
