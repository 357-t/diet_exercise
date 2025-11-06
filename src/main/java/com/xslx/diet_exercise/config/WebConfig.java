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
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.io.File;

@Slf4j
@Configuration
public class WebConfig implements WebMvcConfigurer {

    //    @Value("${file.upload-dir:uploads/}")
//    private String uploadDir;
    @Value("${file.upload-dir:uploads/}")
    private String uploadDir;

//    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        // 配置静态资源映射
//        registry.addResourceHandler("/uploads/**")
//                .addResourceLocations("file:" + uploadDir);
//    }

    //    @Override
//    public void addResourceHandlers(ResourceHandlerRegistry registry) {
//        // 获取项目的绝对路径
//        String projectPath = System.getProperty("user.dir");
//        String absoluteUploadPath = "file:" + projectPath + "/" + uploadDir;
//
//        log.info("项目路径: {}", projectPath);
//        log.info("上传目录绝对路径: {}", absoluteUploadPath);
//
//        // 映射上传目录为静态资源访问路径
//        registry.addResourceHandler("/uploads/**")
//                .addResourceLocations(absoluteUploadPath);
//
//        log.info("静态资源映射配置: /uploads/** -> {}", absoluteUploadPath);
//    }
//@Override
//public void addResourceHandlers(ResourceHandlerRegistry registry) {
//    // 将本地 uploads 文件夹映射到 http://localhost:8080/uploads/**
//    String path = System.getProperty("user.dir") + File.separator + "uploads" + File.separator;
//    registry.addResourceHandler("/uploads/**")
//            .addResourceLocations("file:" + path);
//}
//    @Override
//    public void addCorsMappings(CorsRegistry registry) {
//        registry.addMapping("/**")
//                .allowedOrigins("http://localhost:8080") // 前端服务器地址
//                .allowedMethods("GET", "POST", "PUT", "DELETE")
//                .allowCredentials(true);
//    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        // 确保路径拼接正确（使用File.separator自动适配系统分隔符）
        String uploadPath = System.getProperty("user.dir") + File.separator + uploadDir;
        // 打印实际映射路径，方便调试
        log.info("静态资源映射: /uploads/** -> {}", uploadPath);
        // 映射/upload/**路径到本地uploads文件夹
        registry.addResourceHandler("/uploads/**")
                .addResourceLocations("file:" + uploadPath);
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/**")
                .allowedOriginPatterns("*") // 允许所有前端域名
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}