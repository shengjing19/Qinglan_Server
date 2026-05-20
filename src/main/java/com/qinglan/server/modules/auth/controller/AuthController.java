package com.qinglan.server.modules.auth.controller;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.crypto.digest.BCrypt;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.auth.model.dto.LoginDTO;
import com.qinglan.server.modules.auth.model.entity.User;
import com.qinglan.server.modules.auth.model.vo.LoginVO;
import com.qinglan.server.modules.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    /**
     * 用户登录接口
     */
    @PostMapping("/login")
    public Result<LoginVO> login(@RequestBody LoginDTO loginDTO) {
        // 基础参数校验
        if (!StringUtils.hasText(loginDTO.getUsername()) || !StringUtils.hasText(loginDTO.getPassword())) {
            return Result.fail(400, "用户名或密码不能为空");
        }

        // 根据用户名查询数据库
        LambdaQueryWrapper<User> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(User::getUsername, loginDTO.getUsername());
        User user = userService.getOne(queryWrapper);

        if (user == null) {
            return Result.fail(401, "用户名或密码错误"); // 故意模糊提示，防暴力破解
        }

        // 校验密码 (前端传的明文 vs 数据库里的 BCrypt 密文)
        if (!BCrypt.checkpw(loginDTO.getPassword(), user.getPassword())) {
            return Result.fail(401, "用户名或密码错误");
        }

        // 密码正确，使用 Sa-Token 执行登录，签发 Token
        StpUtil.login(user.getUid());

        // 组装返回给客户端的数据
        LoginVO vo = new LoginVO();
        vo.setToken(StpUtil.getTokenValue()); // 获取刚刚生成的 Token 字符串
        vo.setUsername(user.getUsername());
        vo.setEmail(user.getUseremail());

        return Result.success("登录成功", vo);
    }
}