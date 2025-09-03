package com.example.protest.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.protest.Result;
import com.example.protest.mapper.UserMapper;
import com.example.protest.service.UserService;
import com.example.protest.entity.User;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pro-test")
public class ProTestController {

    @Autowired
    private UserService userService;  // 修正命名规范


    @PostMapping("/login")
    public Result login(@RequestBody User user, HttpSession session) {
        User user1 = userService.login(user.getUsername(), user.getPassword());
        if (user1 != null) {
            session.setAttribute("user", user1);
            return Result.success(user1, "登录成功");
        } else {
            return Result.error("登录失败");
        }
    }
    @GetMapping("/list")
    //指定请求参数 pageNum 的默认值为 1,pageSize同理.result.data是 Page<User> 的实例
    public Result<IPage<User>>getUserList(@RequestParam(defaultValue = "1")Integer pageNum,
                                          @RequestParam(defaultValue = "10") Integer pageSize,
                                          @RequestParam(required = false) String type,
                                          @RequestParam(required = false) String content) {
        IPage<User> userPage = userService.getUserList(pageNum, pageSize,type,content);//若不用搜索，则会出现全部实体

        return Result.success(userPage);
    }

    @PostMapping("/editor")
    public Result editor(@RequestBody User user) {
        boolean success = userService.updateUser(user);
        return Result.success("编辑数据返回成功");
    }
    @PatchMapping("/register")
    public Result insert(@RequestBody User user) {
        boolean success = userService.insert(user);
        if(success) {
            return Result.success("插入数据成功");
        }
        else return Result.error("插入失败了");

    }
  @DeleteMapping("/delete")
    public Result delete(@RequestBody User user) {
        boolean success=userService.delete(user.getId());
        if(success) {
            return  Result.success("删除成功");
        }
        else return Result.error("删除失败了");
  }

}