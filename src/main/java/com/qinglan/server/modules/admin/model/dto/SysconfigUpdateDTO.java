package com.qinglan.server.modules.admin.model.dto;

import lombok.Data;

@Data
public class SysconfigUpdateDTO {
    // 对应轻蓝版本号
    private String version;

    // 对应更新日志
    private String upLogs;

    // 对应更新包大小
    private String upSize;

    // 版权年份
    private String copyright;

    // 下载链接 (后续可以由上传文件接口自动填入，这里也允许手动修改)
    private String upUrl;

    // MD5/SHA256 校验码
    private String upSha256;
}