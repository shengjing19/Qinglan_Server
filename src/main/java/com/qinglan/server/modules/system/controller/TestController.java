package com.qinglan.server.modules.system.controller;

import com.qinglan.server.common.result.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 用于测试环境是否搭建成功的控制器
 */
@RestController
@RequestMapping("/api/v1")
public class TestController {

    @GetMapping("/test")
    public Result<String> testEnvironment() {
        return Result.success("Hello Qinglan! 轻蓝云后端底层框架搭建成功！");
    }

    @GetMapping("/error-test")
    public Result<String> testError() {
        // 模拟一个异常，测试全局异常拦截器是否生效
        int a = 1 / 0;
        return Result.success("这行代码永远不会执行");
    }

    // 模拟一个只有管理员才能调用的后台接口
    @GetMapping("/admin/test")
    public Result<String> adminTest() {
        return Result.success("欢迎您，管理员！");
    }
}