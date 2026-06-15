package com.qinglan.server.modules.appcenter.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("app")
public class App {
    @TableId(value = "app_id", type = IdType.AUTO)
    private Integer appId;
    private String appname;
    private String version;
    private String coverImg;
    private String appBannerImg;
    private String status;
    private String size;
    private String appUrl;
    private String appFile;
    private String appMd5;
    private String supportVersion; // 旗下软件所支持系统版本，自动映射 support_version
}
