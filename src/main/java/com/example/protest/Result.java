package com.example.protest;

/**
 * 它与 DTO 的关系是：Result 是 “容器”，DTO 是容器里的 “具体货物”
 */

import com.baomidou.mybatisplus.core.metadata.IPage;
import lombok.Data;
import com.example.protest.entity.User;
//Result<T>是泛型类噢
// 统一返回结果类
@Data
public class Result<T> {
    // 状态码：200成功，400失败等
    private Integer code;
    // 返回消息
    private String message;
    // 返回数据
    private T data;

    // 私有构造方法，防止直接实例化
    private Result() {}

    // 成功时的返回方法
    public static <T>Result<T> success(T user, String message) {
        Result result = new Result();
        result.setCode(200); // 200表示成功
        result.setMessage(message);
        result.setData(user); // 成功时返回用户数据
        return result;
    }
    public static <T> Result<T> success(T list) {


        return success(list, "操作成功");
    }

    // 失败时的返回方法
    public static <T>Result<T> error(String message) {
        Result result = new Result();
        result.setCode(400); // 400表示失败
        result.setMessage(message);
        result.setData(null); // 失败时通常不返回用户数据
        return result;
    }


}
