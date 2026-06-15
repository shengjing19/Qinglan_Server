package com.qinglan.server.modules.admin.model.dto;

import lombok.Data;

@Data
public class OtherFileSaveDTO {
    private Integer otherId;      // 如果有 id 则是修改，没有 id 则是新增
    private String otherName;     // 文件名称
    private String otherStatus;   // 状态 (如: 开放下载、停止下载)
    private String otherSize;     // 文件大小
    private String otherUrl;      // 下载直链
    private String otherFile;     // 文件全名含后缀
    private String otherMd5;      // 文件MD5
    private String otherRemark;   // 文件备注，用于说明该文件用途
}
