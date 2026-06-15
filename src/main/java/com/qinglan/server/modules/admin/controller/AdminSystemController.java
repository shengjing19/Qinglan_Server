package com.qinglan.server.modules.admin.controller;

import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.admin.model.dto.SysconfigUpdateDTO;
import com.qinglan.server.modules.system.model.entity.Sysconfig;
import com.qinglan.server.modules.system.service.SysconfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/system")
public class AdminSystemController {

    @Autowired
    private SysconfigService sysconfigService;

    /**
     * 获取当前的系统配置 (用于后台网页表单回显)
     */
    @GetMapping("/config")
    public Result<Sysconfig> getConfig() {
        Sysconfig config = sysconfigService.getById(1);
        return Result.success("获取成功", config);
    }

    /**
     * 保存/修改系统配置
     */
    @PostMapping("/update")
    public Result<String> updateConfig(@RequestBody SysconfigUpdateDTO dto) {
        // 简单的参数校验
        if (!StringUtils.hasText(dto.getVersion())) {
            return Result.fail(400, "版本号不能为空");
        }

        // 查出原有的配置 (约定 id=1 永远是主配置)
        Sysconfig config = sysconfigService.getById(1);
        if (config == null) {
            // 极端情况：如果库里没数据，就新建一条
            config = new Sysconfig();
            config.setId(1);
        }

        // 将后台传来的新值覆盖进去
        config.setVersion(dto.getVersion());
        config.setUpLogs(dto.getUpLogs());
        config.setUpSize(dto.getUpSize());
        config.setCopyright(dto.getCopyright());

        // 如果传了 URL 和 Hash，就更新；如果不传，保持原有不变
        if (dto.getUpUrl() != null) config.setUpUrl(dto.getUpUrl());
        if (dto.getUpSha256() != null) config.setUpSha256(dto.getUpSha256());

        // 执行更新操作
        sysconfigService.saveOrUpdate(config);

        return Result.success("系统配置保存成功！客户端已可拉取最新更新", null);
    }
}
