package com.example.usercenter.Common;


public enum ErrorCode {

    // 成功
    SUCCESS(200, "success", ""),
    // 参数错误
    PARAMS_ERROR(40000, "参数错误", ""),
    // 请求数据为空
    NULL_ERROR(40001, "请求数据为空", ""),

    //未登录
    NOT_LOGIN(40100, "未登录", ""),
    // 无权限
    NO_AUTH(40101, "无权限", ""),

    //密码和校验密码不一致
    NO_PASSWORD_ERROR(40002, "密码和校验密码不一致", ""),

    //账号已经存在
    ACCOUNT_EXIST(40003, "账号已经存在", ""),

   // 账号不能包含特殊字符
    ACCOUNT_ERROR(40004, "账号不能包含特殊字符", ""),

    //注册失败
    REGISTER_ERROR(40005, "注册失败", ""),

    //密码错误
    PASSWORD_ERROR(40006, "密码错误", ""),
    //系统错误
    SYSTEM_ERROR(50000, "系统错误", ""),

    //成功删除
   Delete_Success(20000, "成功删除", "");


    private final int code;

    private final String msg;
    private final String description;

    ErrorCode(int code, String msg, String description) {
        this.code = code;
        this.msg = msg;
        this.description = description;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public String getDescription() {
        return description;
    }
}
