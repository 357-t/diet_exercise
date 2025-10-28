package com.xslx.diet_exercise.common;

//枚举类
public enum ResponseCode {
    SUCCESS(200, "SUCCESS"),
    FAIL(400, "FAIL"),
    UNAUTHORIZED(401, "UNAUTHORIZED"),
    FORBIDDEN(403, "FORBIDDEN"),
    ERROR(500, "ERROR");

    private final Integer code;
    private final String msg;
    
    ResponseCode(int code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }
}