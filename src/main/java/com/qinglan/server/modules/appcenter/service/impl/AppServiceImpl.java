package com.qinglan.server.modules.appcenter.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglan.server.mapper.AppMapper;
import com.qinglan.server.modules.appcenter.model.entity.App;
import com.qinglan.server.modules.appcenter.service.AppService;
import org.springframework.stereotype.Service;

@Service
public class AppServiceImpl extends ServiceImpl<AppMapper, App> implements AppService {}