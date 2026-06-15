package com.qinglan.server.modules.appcenter.controller;

import com.qinglan.server.common.result.Result;
import com.qinglan.server.modules.appcenter.model.entity.App;
import com.qinglan.server.modules.appcenter.model.vo.AppDetailVO;
import com.qinglan.server.modules.appcenter.service.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/apps")
public class AppController {

    @Autowired
    private AppService appService;

    /**
     * 获取所有应用列表
     */
    @GetMapping("/list")
    @Cacheable(value = "qinglan:cache", key = "'appList'") // 缓存
    public Result<List<AppDetailVO>> getAppList() {
        List<App> list = appService.list();

        List<AppDetailVO> voList = list.stream().map(app -> {
            AppDetailVO vo = new AppDetailVO();
            vo.setAppId(app.getAppId());
            vo.setAppName(app.getAppname()); // 实体类字段名是 appname
            vo.setVersion(app.getVersion());
            vo.setCoverImg(app.getCoverImg());
            vo.setAppBannerImg(app.getAppBannerImg());
            vo.setStatus(app.getStatus());
            vo.setSize(app.getSize());
            vo.setAppUrl(app.getAppUrl());
            vo.setAppFile(app.getAppFile());
            vo.setAppMd5(app.getAppMd5());
            vo.setSupportVersion(app.getSupportVersion());
            return vo;
        }).collect(Collectors.toList());

        return Result.success("获取成功", voList);
    }
}
