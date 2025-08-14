package com.example.usercenter.pojo.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Email;
import javax.validation.constraints.Pattern;

import java.io.Serial;

/**
 * 用户信息修改请求类
 * 用于封装用户修改个人信息时的请求参数
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserChangeRequest implements java.io.Serializable{
    @Serial
    private static final long serialVersionUID = 8486356817996090291L;
    
    /**
     * 用户ID
     */
    @NotNull(message = "用户ID不能为空")
    private Long id;
    
    /**
     * 用户名
     */
    @NotBlank(message = "用户名不能为空")
    private String username;
    
    /**
     * 头像URL
     */
    private String avatarUrl;
    
    /**
     * 性别
     */
    private String gender;
    
    /**
     * 电话号码
     */
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "电话号码格式不正确")
    private String phone;
    
    /**
     * 邮箱地址
     */
    @Email(message = "邮箱地址格式不正确")
    private String email;


}