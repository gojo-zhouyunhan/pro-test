package com.example.protest.mapper;

import com.example.protest.DTO.CreateTimeUserCountDTO;
import com.example.protest.DTO.UserTypeCountDTO;
import com.example.protest.entity.User;
import com.example.protest.entity.User;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
* @author 17984
* @description 针对表【user(用户表)】的数据库操作Mapper
* @createDate 2025-08-12 15:39:57
* @Entity generator.entity.User
*/
@Mapper
public interface UserMapper extends BaseMapper<User> {

   User getPasswordByUsername(String username);
   List<UserTypeCountDTO> countByUserType();

    List<CreateTimeUserCountDTO> countByCreatedAt();
}




