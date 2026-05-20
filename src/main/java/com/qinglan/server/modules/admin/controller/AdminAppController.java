package com.qinglan.server.modules.admin.controller;

import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.admin.model.dto.AppSaveDTO;
import com.qinglan.server.modules.appcenter.model.entity.App;
import com.qinglan.server.modules.appcenter.service.AppService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/apps")
public class AdminAppController {

    @Autowired
    private AppService appService;

    /**
     * 查询所有应用列表
     */
    @GetMapping("/list")
    public Result<List<App>> getList() {
        return Result.success("获取成功", appService.list());
    }

    /**
     * 新增或修改应用
     * @CacheEvict 会在执行成功后，自动清空 Redis 里 key 为 'appList' 的缓存！
     */
    @PostMapping("/save")
    @CacheEvict(value = "qinglan:cache", allEntries = true)
    public Result<String> saveOrUpdate(@RequestBody AppSaveDTO dto) {
        App app = new App();
        // 使用 Spring 提供的高级工具类，将 DTO 中的同名字段直接拷贝到 Entity 中，省去几十行 set
        BeanUtils.copyProperties(dto, app);

        boolean success = appService.saveOrUpdate(app);
        return success ? Result.success("保存成功", null) : Result.fail(500, "保存失败");
    }

    /**
     * 删除应用
     */
    @DeleteMapping("/delete/{id}")
    @CacheEvict(value = "qinglan:cache", allEntries = true)
    public Result<String> delete(@PathVariable Integer id) {
        boolean success = appService.removeById(id);
        return success ? Result.success("删除成功", null) : Result.fail(500, "删除失败");
    }
}