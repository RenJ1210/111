package com.example.grademanagement.common;

import lombok.Data;

/**
 * 全局统一响应结果类
 * 所有接口统一返回该格式：{code: 状态码, msg: 提示信息, data: 业务数据}
 */
@Data
public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    // 私有构造，强制通过静态方法创建对象
    private Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    /**
     * 成功响应（带数据）
     */
    public static <T> Result<T> success(T data) {
        return new Result<>(200, "操作成功", data);
    }

    /**
     * 成功响应（无数据）
     */
    public static <T> Result<T> success() {
        return new Result<>(200, "操作成功", null);
    }

    /**
     * 失败响应
     */
    public static <T> Result<T> fail(String msg) {
        return new Result<>(500, msg, null);
    }

    /**
     * 失败响应（自定义状态码）
     */
    public static <T> Result<T> fail(Integer code, String msg) {
        return new Result<>(code, msg, null);
    }
}