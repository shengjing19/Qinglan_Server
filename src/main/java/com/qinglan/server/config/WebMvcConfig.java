package com.qinglan.server.config;

import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpUtil;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.context.annotation.Bean;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;

@Configuration
public class WebMvcConfig implements WebMvcConfigurer {

    /**
     * 注册全局路由拦截器 (Sa-Token 鉴权)
     * 负责拦截所有后台 API 请求并校验 Token，同时配置无需鉴权的白名单接口放行规则。
     * @param registry 拦截器注册表
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册 Sa-Token 拦截器，打开鉴权功能
        registry.addInterceptor(new SaInterceptor(handle -> {
            // 除白名单外，所有 /api/v1/ 开头的接口都必须登录 (拥有Token)
            SaRouter.match("/api/v1/**")
                    .notMatch(
                            // 白名单
                            "/api/v1/auth/login",
                            "/api/v1/system/update-info",
                            "/api/v1/home/promotions",
                            "/api/v1/apps/list",      // 涉及到缓存功能的 现在json返回500 待解决
                            "/api/v1/otherfiles/list",
                            "/uploads/**",
                            "/api/v1/test" //测试接口
                    )
                    .check(r -> StpUtil.checkLogin());

            // 所有 /api/v1/admin/ 开头的后台接口，必须具备 admin 角色！
            SaRouter.match("/api/v1/admin/**", r -> StpUtil.checkRole("admin"));

        })).addPathPatterns("/**"); // 拦截所有路径，具体规则交给上方的 SaRouter 判断
    }

    /**
     * 配置全局跨域访问规则 (CORS)
     * 允许不同域名或端口的前端应用访问本后端接口，防止被浏览器的同源策略拦截。
     * 非注册表模式，在 Spring MVC 的分发器之前执行
     */
    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowCredentials(true); // 允许携带凭证
        config.addAllowedOriginPattern("*"); // 允许所有域名 (开发阶段)
        //config.addAllowedOriginPattern("http://localhost:3300"); // 生产环境必须写前端部署的真实域名
        config.addAllowedHeader("*"); // 允许所有请求头
        config.addAllowedMethod("*"); // 允许所有方法 (GET, POST, OPTIONS 等)
        config.setMaxAge(3600L); // 预检请求的缓存时间

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }

    /**
     * 配置静态资源映射处理器。
     * 将客户端对 "/uploads/**" 路径的 URL 访问请求，映射到本地服务器的物理目录 "file:S:/QingLan_Server/uploads/" 中，
     * 主要用于实现系统中上传文件（如图片、附件等）的对外静态访问与预览。
     *
     * @param registry 资源处理器注册表，用于注册和配置静态资源的路由映射规则
     */
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:S:/QingLan_Server/uploads/");
    }
}