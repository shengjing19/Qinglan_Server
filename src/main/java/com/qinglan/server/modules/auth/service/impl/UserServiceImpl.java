package com.qinglan.server.modules.auth.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglan.server.mapper.UserMapper;
import com.qinglan.server.modules.auth.model.entity.User;
import com.qinglan.server.modules.auth.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {}