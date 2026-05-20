package com.qinglan.server.modules.admin.model.dto;

import lombok.Data;

@Data
public class PromotionSaveDTO {
    private Integer id;
    private String cardTitle;
    private String promotionTitle;
    private String mainTitle;
    private String subTitle;
    private String imagePath;
    private Integer sortOrder;
    private Integer isActive; // 1 启用，0 禁用
}