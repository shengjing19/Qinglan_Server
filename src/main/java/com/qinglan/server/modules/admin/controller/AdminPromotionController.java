package com.qinglan.server.modules.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.admin.model.dto.PromotionSaveDTO;
import com.qinglan.server.modules.home.model.entity.PromotionCard;
import com.qinglan.server.modules.home.service.PromotionCardService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/promotions")
public class AdminPromotionController {

    @Autowired
    private PromotionCardService promotionService;

    /**
     * 查询所有轮播图 (包含被禁用的)
     */
    @GetMapping("/list")
    public Result<List<PromotionCard>> getList() {
        // 后台显示按照排序权重排列
        LambdaQueryWrapper<PromotionCard> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByAsc(PromotionCard::getSortOrder);
        return Result.success("获取成功", promotionService.list(queryWrapper));
    }

    /**
     * 新增或修改轮播图
     * 清理 key 为 'promotions' 的 Redis 缓存
     */
    @PostMapping("/save")
    @CacheEvict(value = "qinglan:cache", allEntries = true)
    public Result<String> saveOrUpdate(@RequestBody PromotionSaveDTO dto) {
        PromotionCard card = new PromotionCard();
        BeanUtils.copyProperties(dto, card);

        // 如果是新增，填充创建时间
        if (card.getId() == null) {
            card.setCreatedAt(LocalDateTime.now());
        }

        boolean success = promotionService.saveOrUpdate(card);
        return success ? Result.success("保存成功", null) : Result.fail(500, "保存失败");
    }

    /**
     * 删除轮播图
     */
    @DeleteMapping("/delete/{id}")
    @CacheEvict(value = "qinglan:cache", allEntries = true)
    public Result<String> delete(@PathVariable Integer id) {
        boolean success = promotionService.removeById(id);
        return success ? Result.success("删除成功", null) : Result.fail(500, "删除失败");
    }
}