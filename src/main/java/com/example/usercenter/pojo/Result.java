package com.example.usercenter.pojo;

import com.example.usercenter.Common.ErrorCode;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Result<T> implements Serializable {
    @Serial
    private static final long serialVersionUID = -3499909358398658499L;
    private int code;
    private String msg;
    private T data;
    private String description;


    /**
     * 带数据的成功响应
     * @param data
     * @param <T>
     * @return
     * @Author DDD
     */

    public static <T> Result<T> success(T data) {return  new Result<>(200, "success", data, "");}

    /**
     * 成功,传入ErrorCode枚举
     * @param errorCode
     * @param <T>
     * @return
     */
    public static <T> Result<T> success(ErrorCode errorCode) {return new Result<>(errorCode.getCode(), errorCode.getMsg(), null, errorCode.getDescription());}

    /**
     * 不带数据的成功响应
     * @param <T>
     * @return
     */

    public static <T> Result<T> success() {return new Result<>(200, "success", null, "");}
    /**
     * 失败,不传入ErrorCode的响应
     * @param code
     * @param message
     * @param description
     * @param <T>
     * @return
     */
    public static <T> Result<T> error(int code,String message,String description) {return new Result<>(code, message, null, description);}

    /**
     * 失败,传入ErrorCode枚举
     * @param errorCode
     * @param <T>
     * @return
     */
    public static <T> Result<T> error(ErrorCode errorCode) {return new Result<>(errorCode.getCode(), errorCode.getMsg(), null, errorCode.getDescription());}
}
