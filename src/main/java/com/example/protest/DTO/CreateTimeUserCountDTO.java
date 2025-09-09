package com.example.protest.DTO;

import lombok.Data;

@Data
public class CreateTimeUserCountDTO {
    private String createdAt;
    private Integer count;
    public CreateTimeUserCountDTO() {}
    public CreateTimeUserCountDTO(String createdAt, Integer count) {
        this.createdAt = createdAt;
        this.count = count;
    }
}
