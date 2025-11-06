package com.xslx.diet_exercise.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
@CrossOrigin // 🔥 允许跨域（前后端分离必须要加）
public class UploadController {

    @PostMapping("/image")
    public Map<String, Object> uploadImage(@RequestParam("file") MultipartFile file) {
        Map<String, Object> result = new HashMap<>();
        try {
            // ✅ 文件名防重
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();

            // ✅ 保存到项目运行目录下的 uploads 文件夹
            String uploadDir = System.getProperty("user.dir") + File.separator + "uploads";
            File dir = new File(uploadDir);
            if (!dir.exists()) dir.mkdirs();

            // ✅ 保存文件
            File dest = new File(dir, fileName);
            file.transferTo(dest);

            // ✅ 返回可访问 URL
            String url = "/uploads/" + fileName;
            result.put("url", url);
            result.put("message", "success");
        } catch (IOException e) {
            result.put("error", e.getMessage());
        }
        return result;
    }
}
