package com.qinglan.server.modules.otherfile.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qinglan.server.mapper.OtherFileMapper;
import com.qinglan.server.modules.otherfile.model.entity.OtherFile;
import com.qinglan.server.modules.otherfile.service.OtherFileService;
import org.springframework.stereotype.Service;

@Service
public class OtherFileServiceImpl extends ServiceImpl<OtherFileMapper, OtherFile> implements OtherFileService {}