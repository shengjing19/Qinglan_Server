package com.qinglan.server.modules.admin.model.vo;

import lombok.Data;

@Data
public class FileUploadVO {
    private String fileName;    // 文件原名 (如: update.zip)
    private String url;         // 生成的下载直链
    private String fileSize;    // 格式化后的文件大小 (如: 15.2 MB)
    private String md5;         // MD5 校验码
    private String sha256;      // SHA-256 校验码
}