package com.qinglan.server.modules.home.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.home.model.entity.PromotionCard;
import com.qinglan.server.modules.home.model.vo.PromotionVO;
import com.qinglan.server.modules.home.service.PromotionCardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.cache.annotation.Cacheable;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/home")
public class PromotionController {

    @Autowired
    private PromotionCardService promotionService;

    /**
     * 获取启用的轮播图列表
     */
    @GetMapping("/promotions")
    @Cacheable(value = "qinglan:cache", key = "'promotions'") // 缓存
    public Result<List<PromotionVO>> getPromotions() {
        // 使用 MyBatis-Plus 构造查询条件：isActive = 1，并按 sortOrder 升序排列
        LambdaQueryWrapper<PromotionCard> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(PromotionCard::getIsActive, 1)
                .orderByAsc(PromotionCard::getSortOrder);

        List<PromotionCard> list = promotionService.list(queryWrapper);

        // 使用 Java 8 Stream 将 Entity 列表转换为 VO 列表
        List<PromotionVO> voList = list.stream().map(card -> {
            PromotionVO vo = new PromotionVO();
            vo.setCardTitle(card.getCardTitle());
            vo.setPromotionTitle(card.getPromotionTitle());
            vo.setMainTitle(card.getMainTitle());
            vo.setSubTitle(card.getSubTitle());
            vo.setImagePath(card.getImagePath());
            return vo;
        }).collect(Collectors.toList());

        return Result.success("获取成功", voList);
    }
}