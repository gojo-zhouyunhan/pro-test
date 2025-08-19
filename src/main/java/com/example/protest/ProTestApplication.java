package com.example.protest;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.protest.mapper") // 扫描 Mapper 接口所在包
public class ProTestApplication {
    public static void main(String[] args) {
        SpringApplication.run(ProTestApplication.class, args);
    }
}