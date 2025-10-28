package com.xslx.diet_exercise.controller;

import com.xslx.diet_exercise.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.File;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/test")
public class TestController {
    
    @Value("${file.upload-dir:uploads/}")
    private String uploadDir;
    
    @GetMapping("/file-config")
    public Result<Map<String, String>> testFileConfig() {
        Map<String, String> config = new HashMap<>();
        
        // 项目路径
        String projectPath = System.getProperty("user.dir");
        config.put("projectPath", projectPath);
        
        // 上传目录信息
        File uploadDirFile = new File(uploadDir);
        config.put("uploadDirConfig", uploadDir);
        config.put("uploadDirAbsolutePath", uploadDirFile.getAbsolutePath());
        config.put("uploadDirExists", String.valueOf(uploadDirFile.exists()));
        config.put("uploadDirWritable", String.valueOf(uploadDirFile.canWrite()));
        
        // 列出上传目录中的文件
        if (uploadDirFile.exists() && uploadDirFile.isDirectory()) {
            File[] files = uploadDirFile.listFiles();
            if (files != null) {
                config.put("fileCount", String.valueOf(files.length));
                for (int i = 0; i < Math.min(files.length, 5); i++) {
                    config.put("file_" + i, files[i].getName());
                }
            }
        }
        
        return Result.success(config);
    }
}