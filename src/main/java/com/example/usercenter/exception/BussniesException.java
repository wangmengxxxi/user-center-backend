package com.example.usercenter.exception;

import com.example.usercenter.Common.ErrorCode;
import lombok.extern.slf4j.Slf4j;

@Slf4j

public class BussniesException extends RuntimeException{
    private  int code;
    private  String description;

    public BussniesException(String message, int code, String description) {
        super(message);
        this.code = code;
        this.description = description;
    }

    public BussniesException(ErrorCode errorCode){
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
        this.description = errorCode.getDescription();
    }

    public BussniesException(ErrorCode errorCode, String message){
        super(errorCode.getMsg());
        this.code = errorCode.getCode();
        this.description =message;
    }


    public int getCode() {
        return code;
    }

    public void setCode(int code) {
        this.code = code;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
