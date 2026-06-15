package com.qinglan.server.modules.otherfile.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.otherfile.model.entity.OtherFile;
import com.qinglan.server.modules.otherfile.model.vo.OtherFileVO;
import com.qinglan.server.modules.otherfile.service.OtherFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/otherfiles")
public class OtherFileController {

    @Autowired
    private OtherFileService otherFileService;

    /**
     * 获取其他文件列表 (支持通过 keyword 进行模糊搜索)
     */
    @GetMapping("/list")
    @Cacheable(value = "qinglan:cache", key = "'otherfiles:' + (#keyword != null ? #keyword : 'all')")
    public Result<List<OtherFileVO>> getOtherFileList(@RequestParam(required = false) String keyword) {

        LambdaQueryWrapper<OtherFile> queryWrapper = new LambdaQueryWrapper<>();
        // 如果传入了 keyword，则拼上 LIKE 查询
        if (StringUtils.hasText(keyword)) {
            queryWrapper.like(OtherFile::getOtherName, keyword);
        }

        List<OtherFile> list = otherFileService.list(queryWrapper);

        List<OtherFileVO> voList = list.stream().map(file -> {
            OtherFileVO vo = new OtherFileVO();
            vo.setOtherId(file.getOtherId());
            vo.setOtherName(file.getOtherName());
            vo.setOtherStatus(file.getOtherStatus());
            vo.setOtherSize(file.getOtherSize());
            vo.setOtherUrl(file.getOtherUrl());
            vo.setOtherFile(file.getOtherFile());
            vo.setOtherMd5(file.getOtherMd5());
            vo.setOtherRemark(file.getOtherRemark());
            return vo;
        }).collect(Collectors.toList());

        // 如果查不到数据，虽然是正常的业务逻辑，但可以给一个友好的提示
        if(voList.isEmpty()){
            return Result.success("未查询到相关数据", voList);
        }

        return Result.success("获取成功", voList);
    }
}
