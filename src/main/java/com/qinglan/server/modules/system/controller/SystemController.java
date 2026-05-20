package com.qinglan.server.modules.system.controller;

import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.system.model.entity.Sysconfig;
import com.qinglan.server.modules.system.model.vo.UpdateInfoVO;
import com.qinglan.server.modules.system.service.SysconfigService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
public class SystemController {

    @Autowired
    private SysconfigService sysconfigService;

    /**
     * 获取系统配置与更新信息
     */
    @GetMapping("/update-info")
    public Result<UpdateInfoVO> getUpdateInfo() {
        // sysconfig 表中只有一条数据，且 id 为 1
        Sysconfig config = sysconfigService.getById(1);
        if (config == null) {
            return Result.fail(404, "系统配置不存在");
        }

        // 将 Entity 数据转换成前端需要的 VO
        UpdateInfoVO vo = new UpdateInfoVO();
        vo.setServerVersion(config.getVersion());
        vo.setUpdateSize(config.getUpSize());
        vo.setDownloadUrl(config.getUpUrl());
        vo.setSha256(config.getUpSha256());
        vo.setCopyright(config.getCopyright());

        // 处理数据库中的换行符转义 (将文字的 "\\n" 替换为真实的 "\n")
        String logs = config.getUpLogs();
        if (logs != null) {
            logs = logs.replace("\\n", "\n");
        }
        vo.setUpdateLogs(logs);

        return Result.success("获取成功", vo);
    }
}