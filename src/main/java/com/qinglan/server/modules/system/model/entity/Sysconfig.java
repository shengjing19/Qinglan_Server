package com.qinglan.server.modules.system.model.entity;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("sysconfig")
public class Sysconfig {
    @TableId // 这张表没设置自增，所以只写 @TableId
    private Integer id;
    private String version;
    private String upLogs;    // 自动映射 up_logs
    private String upSize;
    private String copyright;
    private String devCode;
    private String upUrl;
    private String upSha256;
}