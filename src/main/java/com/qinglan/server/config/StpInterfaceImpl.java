package com.qinglan.server.config;

import cn.dev33.satoken.stp.StpInterface;
import com.qinglan.server.modules.auth.model.entity.User;
import com.qinglan.server.modules.auth.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Sa-Token 自定义权限加载接口实现类
 */
@Component
public class StpInterfaceImpl implements StpInterface {

    @Autowired
    private UserService userService;

    /**
     * 返回一个账号所拥有的权限码集合 (暂时只用角色，不用细粒度权限，因此返回空集合)
     */
    @Override
    public List<String> getPermissionList(Object loginId, String loginType) {
        return new ArrayList<>();
    }

    /**
     * 返回一个账号所拥有的角色标识集合
     */
    @Override
    public List<String> getRoleList(Object loginId, String loginType) {
        List<String> list = new ArrayList<>();
        try{
            // loginId 是 AuthController 中 StpUtil.login(user.getUid()) 传进去的 UID
            Integer uid = Integer.valueOf(loginId.toString());
            User user = userService.getById(uid);

            if (user != null && user.getRole() != null) {
                // 将数据库里 user 表的 role 字段 加入角色列表
                list.add(user.getRole());
            }
        } catch (NumberFormatException e) {
            // 如果解析出来的 loginId 不是数字，就忽略，返回空权限
        }
        return list;
    }
}