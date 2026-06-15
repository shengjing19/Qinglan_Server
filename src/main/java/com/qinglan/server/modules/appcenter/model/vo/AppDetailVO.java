package com.qinglan.server.modules.appcenter.model.vo;

import lombok.Data;

@Data
public class AppDetailVO {
    private Integer appId;
    private String appName;
    private String version;
    private String coverImg;
    private String appBannerImg;
    private String status;
    private String size;
    private String appUrl;
    private String appFile;
    private String appMd5;
    private String supportVersion;
}
