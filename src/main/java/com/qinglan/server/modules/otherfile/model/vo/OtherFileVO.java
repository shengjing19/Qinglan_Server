package com.qinglan.server.modules.otherfile.model.vo;

import lombok.Data;

@Data
public class OtherFileVO {
    private Integer otherId;
    private String otherName;
    private String otherStatus;
    private String otherSize;
    private String otherUrl;
    private String otherFile;
    private String otherMd5;
    private String otherRemark;
}
