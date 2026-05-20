package com.qinglan.server.modules.home.model.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@TableName("promotion_cards")
public class PromotionCard {
    @TableId(type = IdType.AUTO)
    private Integer id;
    private String cardTitle;
    private String promotionTitle;
    private String mainTitle;
    private String subTitle;
    private String imagePath;
    private Integer sortOrder;
    private Integer isActive;
    private LocalDateTime createdAt;
}