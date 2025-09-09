package com.example.protest.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.example.protest.DTO.CreateTimeUserCountDTO;
import com.example.protest.DTO.UserTypeCountDTO;
import com.example.protest.entity.User;
import com.example.protest.service.UserService;
import com.example.protest.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;  // 导入注解
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    @Autowired  // 添加注入注解
    private UserMapper usermapper;


    @Override
    public User login(String username, String password) {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username)
                .eq("password", password);  // 补充密码校验条件
        return usermapper.selectOne(queryWrapper);
    }



    @Override
    public Page<User> getUserList(Integer pageNum, Integer pageSize,String type, String content)//根据type的参数类型，搜对应关键词的实体
    {
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        if(StringUtils.hasText(type)&&StringUtils.hasText(content)){
            switch (type){
                case "username":
                    queryWrapper.like("username", content);//likeRight匹配 username 字段以 content 开头的记录 .like（全模糊匹配，即字段中任意位置包含内容就匹配）
                    break;
                case "status":
                    queryWrapper.eq("status", content);
                    break;
                    default:
                        break;


            }

        }


        Page<User> page = new Page<>(pageNum, pageSize);
        return usermapper.selectPage(page, queryWrapper);
    }

    @Override
    public boolean updateUser(User user) {
        LocalDateTime now = LocalDateTime.now();
        user.setUpdatedAt(now);
        // 1. 校验ID是否存在（避免更新不存在的用户）
        if (user.getId() == null) {
            throw new IllegalArgumentException("用户ID不能为空");
        }
        // 2. 调用MyBatis-Plus的updateById方法（自动更新非空字段）
        // 注意：如果数据库中该ID不存在，会返回false
        return usermapper.updateById(user) > 0;

    }

    //插入，同时给新纪录附上创建时间
    public boolean insert(User user){
        LocalDateTime date=LocalDateTime.now();
        user.setCreatedAt(date);
        user.setUpdatedAt(date);
        user.setId(null);
       int num= usermapper.insert(user);
        if (num==0) {
            throw new IllegalArgumentException("后端插入有问题");
        }
        return num> 0;
    }
   //删除
    public boolean delete(Long id){

        int num= usermapper.deleteById(id);
        if (num==0) {
            throw new IllegalArgumentException("后端删除有问题");
        }
        return num > 0;
    }

    public List<UserTypeCountDTO> countByUserType(){
     return usermapper.countByUserType();
    }
   public List<CreateTimeUserCountDTO> countByCreatedAt(){
        return usermapper.countByCreatedAt();
    }
}