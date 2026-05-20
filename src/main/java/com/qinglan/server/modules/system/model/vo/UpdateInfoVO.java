package com.qinglan.server.modules.system.model.vo;

import lombok.Data;

@Data
public class UpdateInfoVO {
    private String serverVersion;
    private String updateLogs;
    private String updateSize;
    private String downloadUrl;
    private String sha256;
    private String copyright;
}