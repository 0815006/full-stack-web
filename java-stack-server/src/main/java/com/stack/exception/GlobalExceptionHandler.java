package com.stack.exception;

import cn.dev33.satoken.exception.NotLoginException;
import com.stack.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(NotLoginException.class)
    public Result<Void> handlerNotLoginException(NotLoginException nle) {
        return Result.error(401, "未登录或登录已过期");
    }

    @ExceptionHandler(Exception.class)
    public Result<Void> handlerException(Exception e) {
        log.error("系统异常: ", e);
        return Result.error(500, e.getMessage());
    }
}
