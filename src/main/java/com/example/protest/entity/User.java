package com.example.protest.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.TableField;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class User {
    // 配置ID自增
    @TableId(type = IdType.AUTO)
    private Long id;

    private String username;

    private String password;

    private Integer status;

    // 可以添加自动填充配置，优化创建时间和更新时间的设置
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createdAt;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updatedAt;

    private String userType;
    // 无参构造方法
    public User() {
    }

    // 带参构造方法（不含id，因为id自增）
    public User(String username, String password, Integer status) {
        this.username = username;
        this.password = password;
        this.status = status;
    }
}
