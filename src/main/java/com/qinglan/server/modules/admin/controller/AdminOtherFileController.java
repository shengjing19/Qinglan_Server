package com.qinglan.server.modules.admin.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.admin.model.dto.OtherFileSaveDTO;
import com.qinglan.server.modules.otherfile.model.entity.OtherFile;
import com.qinglan.server.modules.otherfile.service.OtherFileService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/admin/otherfiles")
public class AdminOtherFileController {

    @Autowired
    private OtherFileService otherFileService;

    /**
     * 查询所有其他文件列表 (后台全量查看)
     */
    @GetMapping("/list")
    public Result<List<OtherFile>> getList() {
        // 按照 ID 倒序排列，最新添加的在最前面
        LambdaQueryWrapper<OtherFile> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.orderByDesc(OtherFile::getOtherId);
        return Result.success("获取成功", otherFileService.list(queryWrapper));
    }

    /**
     * 新增或修改其他文件
     * @CacheEvict 全量清理缓存，防止客户端看到旧数据
     */
    @PostMapping("/save")
    @CacheEvict(value = "qinglan:cache", allEntries = true)
    public Result<String> saveOrUpdate(@RequestBody OtherFileSaveDTO dto) {
        OtherFile otherFile = new OtherFile();
        // 属性拷贝 DTO -> Entity
        BeanUtils.copyProperties(dto, otherFile);

        boolean success = otherFileService.saveOrUpdate(otherFile);
        return success ? Result.success("保存成功", null) : Result.fail(500, "保存失败");
    }

    /**
     * 删除其他文件
     */
    @DeleteMapping("/delete/{id}")
    @CacheEvict(value = "qinglan:cache", allEntries = true)
    public Result<String> delete(@PathVariable Integer id) {
        boolean success = otherFileService.removeById(id);
        return success ? Result.success("删除成功", null) : Result.fail(500, "删除失败");
    }
}