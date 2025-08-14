package com.example.usercenter.pojo.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serial;
import java.io.Serializable;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserLoginRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -1185350576051649896L;
    private String userAccount;
    private String userPassword;
   
}
