package com.ruoyi.framework.config;

import cn.dev33.satoken.dao.SaTokenDao;
import cn.dev33.satoken.interceptor.SaInterceptor;
import cn.dev33.satoken.jwt.StpLogicJwtForSimple;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpInterface;
import cn.dev33.satoken.stp.StpLogic;
import cn.dev33.satoken.stp.StpUtil;
import com.ruoyi.common.utils.spring.SpringUtils;
import com.ruoyi.framework.config.properties.SecurityProperties;
import com.ruoyi.framework.handler.AllUrlHandler;
import com.ruoyi.framework.satoken.dao.PlusSaTokenDao;
import com.ruoyi.framework.satoken.service.SaPermissionImpl;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * sa-token 配置
 *
 * @author Lion Li
 */
@RequiredArgsConstructor
@Slf4j
@Configuration
public class SaTokenConfig implements WebMvcConfigurer {

    private final SecurityProperties securityProperties;

    /**
     * 注册sa-token的拦截器
     */
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册路由拦截器，自定义验证规则
        registry.addInterceptor(new SaInterceptor(handler -> {
            AllUrlHandler allUrlHandler = SpringUtils.getBean(AllUrlHandler.class);
            // 登录验证 -- 排除多个路径
            SaRouter
                // 获取所有的
                .match(allUrlHandler.getUrls())
                // 对未排除的路径进行检查
                .check(() -> {
                    // 检查是否登录 是否有token
                    StpUtil.checkLogin();

                    // 有效率影响 用于临时测试
                    // if (log.isDebugEnabled()) {
                    //     log.info("剩余有效时间: {}", StpUtil.getTokenTimeout());
                    //     log.info("临时有效时间: {}", StpUtil.getTokenActiveTimeout());
                    // }

                });
        })).addPathPatterns("/**")
            // 排除不需要拦截的路径
            .excludePathPatterns("/api/interactiveData/prescriptionInfo")
            .excludePathPatterns("/api/interactiveData/getDrugInventory")
            .excludePathPatterns("/dec/prescriptionDetail/listNew")
            .excludePathPatterns("/dec/drugDict/listNew")
            .excludePathPatterns("/decUser/userReceiveAddress/listNew")
            .excludePathPatterns("/decUser/userReceiveAddress/removeNew")
            .excludePathPatterns("/dec/prescription/addNew")
            .excludePathPatterns("/decUser/userReceiveAddress/addNew")
            .excludePathPatterns("/decUser/userReceiveAddress/**")
            .excludePathPatterns("/dec/prescriptionStatus/listNew")
            .excludePathPatterns("/dec/printRecord/**")
            .excludePathPatterns("/dec/decmallorder/luyouCX")
            .excludePathPatterns("/dec/prescriptionDrug/listNew")
            .excludePathPatterns("/sse/subscribe")
            .excludePathPatterns("/dec/prescriptionDetail/list")
            .excludePathPatterns("/system/dict/data/type/**")
            .excludePathPatterns("/decUser/evaluations/addNew")
            .excludePathPatterns("/decUser/evaluations/**")
            .excludePathPatterns("/dec/prescriptionDrug/list")
            .excludePathPatterns("/dec/prescriptionDrug/commonlyMedicinal")
            .excludePathPatterns("/api/files/**")
            .excludePathPatterns(securityProperties.getExcludes());
    }

    @Bean
    public StpLogic getStpLogicJwt() {
        // Sa-Token 整合 jwt (简单模式)
        return new StpLogicJwtForSimple();
    }

    /**
     * 权限接口实现(使用bean注入方便用户替换)
     */
    @Bean
    public StpInterface stpInterface() {
        return new SaPermissionImpl();
    }

    /**
     * 自定义dao层存储
     */
    @Bean
    public SaTokenDao saTokenDao() {
        return new PlusSaTokenDao();
    }

}
