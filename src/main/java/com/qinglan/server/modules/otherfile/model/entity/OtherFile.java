package com.qinglan.server.modules.otherfile.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

@Data
@TableName("other")
public class OtherFile {
    @TableId(value = "other_id", type = IdType.AUTO)
    private Integer otherId;
    private String otherName;
    private String otherStatus;
    private String otherSize;
    private String otherUrl;
    private String otherFile;
    private String otherMd5;
    private String otherRemark; // 文件备注，自动映射 other_remark
}
