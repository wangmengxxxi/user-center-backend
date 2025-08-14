package com.example.usercenter.exception;

import com.example.usercenter.Common.ErrorCode;
import com.example.usercenter.pojo.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 捕捉到业务异常后返回给前端对应信息
     * @param e 自定义异常
     * @return
     */
    @ExceptionHandler(BussniesException.class)
    public Result<?> bussniesExceptionHandler(BussniesException e) {
        log.error("bussniesException: " + e.getMessage(), e);
        return Result.error(e.getCode(), e.getMessage(), e.getDescription());
    }

    /**
     * 捕捉到运行时异常后返回给前端对应信息
     * @param e 运行时异常
     * @return
     */
    @ExceptionHandler(RuntimeException.class)
    public Result<?> runtimeExceptionHandler(RuntimeException e) {
        log.error("runtimeException: " + e.getMessage(), e);
        return Result.error(ErrorCode.SYSTEM_ERROR);
    }


}
