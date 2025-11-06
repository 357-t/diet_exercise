package com.xslx.diet_exercise.common;

import lombok.Data;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

@Data
public class Result<T> implements Serializable {
    private Integer code;
    private String msg;
    private T data;
    private Map<String, Object> map = new HashMap<>();

    public Result() {}

    public Result(Integer code, String msg, T data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg(), data);
    }

    public static <T> Result<T> success() {
        return new Result<>(ResponseCode.SUCCESS.getCode(), ResponseCode.SUCCESS.getMsg(), null);
    }

    public static <T> Result<T> fail(String msg) {
        return new Result<>(ResponseCode.FAIL.getCode(), msg, null);
    }

    public static <T> Result<T> error(String msg) {
        return new Result<>(ResponseCode.ERROR.getCode(), msg, null);
    }

    public Result<T> add(String key, Object value) {
        this.map.put(key, value);
        return this;
    }
    public static <T> Result<T> success(String msg, T data) {
        return new Result<>(ResponseCode.SUCCESS.getCode(), msg, data);
    }
}