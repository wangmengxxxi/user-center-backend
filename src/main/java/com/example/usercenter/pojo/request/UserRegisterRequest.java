package com.example.usercenter.pojo.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRegisterRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 4551807768306814479L;
    //生成序列化id


    private String userAccount;
    private String userPassword;
    private String checkPassword;
}
