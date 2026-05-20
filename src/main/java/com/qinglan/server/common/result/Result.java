package com.qinglan.server.common.result;

import lombok.Data;

/**
 * 统一接口返回载荷
 */
@Data
public class Result<T> {

    private Integer code; // 状态码：200成功，500失败等
    private String msg;   // 提示信息
    private T data;       // 实际的数据体 (可以是对象、List等)

    // 成功（无数据返回）
    public static <T> Result<T> success() {
        return success(null);
    }

    // 成功（有数据返回）
    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }

    // 成功（自定义提示语和数据）
    public static <T> Result<T> success(String msg, T data) {
        Result<T> result = new Result<>();
        result.setCode(200);
        result.setMsg(msg);
        result.setData(data);
        return result;
    }

    // 失败
    public static <T> Result<T> fail(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        result.setData(null);
        return result;
    }
}