package com.qinglan.server.modules.system.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglan.server.mapper.SysconfigMapper;
import com.qinglan.server.modules.system.model.entity.Sysconfig;
import com.qinglan.server.modules.system.service.SysconfigService;
import org.springframework.stereotype.Service;

@Service
public class SysconfigServiceImpl extends ServiceImpl<SysconfigMapper, Sysconfig> implements SysconfigService {}