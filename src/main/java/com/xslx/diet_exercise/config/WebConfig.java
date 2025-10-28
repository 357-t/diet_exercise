package com.xslx.diet_exercise.config;

import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.extension.plugins.MybatisPlusInterceptor;
import com.baomidou.mybatisplus.extension.plugins.inner.PaginationInnerInterceptor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.validation.beanvalidation.MethodValidationPostProcessor;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.filter.CorsFilter;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${file.upload-dir:uploads/}")
    private String uploadDir;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 获取项目的绝对路径
        String projectPath = System.getProperty("user.dir");
        String absoluteUploadPath = "file:" + projectPath + "/" + uploadDir;

        log.info("项目路径: {}", projectPath);
        log.info("上传目录绝对路径: {}", absoluteUploadPath);

        // 映射上传目录为静态资源访问路径
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations(absoluteUploadPath);

        log.info("静态资源映射配置: /uploads/** -> {}", absoluteUploadPath);

        // 同时映射相对路径，确保兼容性
        registry.addResourceHandler("/static/uploads/**")
                .addResourceLocations("file:uploads/");
    }
}