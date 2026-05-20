package com.qinglan.server.common.exception;

import cn.dev33.satoken.exception.NotLoginException;
import cn.dev33.satoken.exception.NotRoleException;
import com.qinglan.server.common.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * 全局异常处理器
 */
@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    /**
     * 拦截 404 找不到资源的异常 (专治 favicon.ico 报错)
     */
    @ExceptionHandler(NoResourceFoundException.class)
    public Result<Object> handleNoResourceFoundException(NoResourceFoundException e) {
        // 这里用 log.warn 简单记录一行即可，不打印完整的堆栈(e)
        log.warn("拦截到无效的资源请求: {}", e.getResourcePath());
        return Result.fail(404, "接口或静态资源不存在");
    }

    /**
     * 捕获所有未知的 Exception 异常
     */
    @ExceptionHandler(Exception.class)
    public Result<Object> handleException(Exception e) {
        // 在后台控制台打印完整的错误堆栈，方便开发者排错
        log.error("系统发生异常: ", e);

        // 返回给前端友好的 JSON 提示
        return Result.fail(500, "服务器内部异常: " + e.getMessage());
    }

    /**
     * 捕获未登录或 Token 失效的异常
     */
    @ExceptionHandler(NotLoginException.class)
    public Result<Object> handleNotLoginException(NotLoginException e) {
        return Result.fail(401, "未登录或Token已失效，请重新登录");
    }

    /**
     * 捕获角色权限不足异常 (防越权)
     */
    @ExceptionHandler(NotRoleException.class)
    public Result<Object> handleNotRoleException(NotRoleException e) {
        return Result.fail(403, "权限不足，拒绝访问此管理接口"); // 403 Forbidden
    }

}