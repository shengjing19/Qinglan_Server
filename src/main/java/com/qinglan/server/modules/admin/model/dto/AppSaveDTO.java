package com.qinglan.server.modules.admin.model.dto;

import lombok.Data;

@Data
public class AppSaveDTO {
    private Integer appId; // 如果有 id 则是修改，没有 id 则是新增
    private String appname;
    private String version;
    private String coverImg;
    private String appBannerImg;
    private String status;
    private String size;
    private String appUrl;
    private String appFile;
    private String appMd5;
}