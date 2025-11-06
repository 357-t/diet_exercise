package com.xslx.diet_exercise.utils;

import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public class ImageUtil {
    
    private static final Path IMAGE_STORAGE = Paths.get("uploads/images").toAbsolutePath().normalize();
    private static final long MAX_FILE_SIZE = 2 * 1024 * 1024; // 2MB
    
    static {
        try {
            Files.createDirectories(IMAGE_STORAGE);
        } catch (IOException e) {
            throw new RuntimeException("无法创建图片存储目录", e);
        }
    }
    
    /**
     * 保存图片文件到本地存储
     */
    public static String saveImageFile(MultipartFile imageFile) throws IOException {
        validateImageFile(imageFile);
        
        String originalFileName = imageFile.getOriginalFilename();
        String fileExtension = getFileExtension(originalFileName);
        String fileName = UUID.randomUUID().toString() + "." + fileExtension;
        
        Path targetPath = IMAGE_STORAGE.resolve(fileName);
        Files.copy(imageFile.getInputStream(), targetPath);
        
        return fileName;
    }
    
    /**
     * 加载图片字节数据
     */
    public static byte[] loadImageBytes(String fileName) throws IOException {
        if (fileName == null || fileName.trim().isEmpty()) {
            return null;
        }
        
        Path filePath = IMAGE_STORAGE.resolve(fileName).normalize();
        
        // 安全检查：确保文件路径在存储目录内
        if (!filePath.startsWith(IMAGE_STORAGE)) {
            throw new SecurityException("非法文件路径访问");
        }
        
        if (Files.exists(filePath)) {
            return Files.readAllBytes(filePath);
        }
        return null;
    }
    
    /**
     * 删除图片文件
     */
    public static boolean deleteImageFile(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }
        
        try {
            Path filePath = IMAGE_STORAGE.resolve(fileName).normalize();
            
            // 安全检查
            if (!filePath.startsWith(IMAGE_STORAGE)) {
                return false;
            }
            
            return Files.deleteIfExists(filePath);
        } catch (IOException e) {
            return false;
        }
    }
    
    /**
     * 验证图片文件
     */
    public static void validateImageFile(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("图片文件不能为空");
        }
        
        String contentType = file.getContentType();
        if (contentType == null || !contentType.startsWith("image/")) {
            throw new IllegalArgumentException("只支持图片文件类型");
        }
        
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new IllegalArgumentException("图片大小不能超过2MB");
        }
    }
    
    /**
     * 根据文件名获取文件扩展名
     */
    public static String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "jpg";
        }
        return fileName.substring(fileName.lastIndexOf(".") + 1).toLowerCase();
    }
    
    /**
     * 根据文件名获取内容类型
     */
    public static String getContentType(String fileName) {
        String extension = getFileExtension(fileName);
        switch (extension) {
            case "jpg":
            case "jpeg":
                return "image/jpeg";
            case "png":
                return "image/png";
            case "gif":
                return "image/gif";
            case "webp":
                return "image/webp";
            default:
                return "image/jpeg";
        }
    }
    
    /**
     * 检查文件是否存在
     */
    public static boolean fileExists(String fileName) {
        if (fileName == null || fileName.trim().isEmpty()) {
            return false;
        }
        
        try {
            Path filePath = IMAGE_STORAGE.resolve(fileName).normalize();
            return Files.exists(filePath) && Files.isRegularFile(filePath);
        } catch (Exception e) {
            return false;
        }
    }
    
    /**
     * 获取存储目录路径
     */
    public static Path getStoragePath() {
        return IMAGE_STORAGE;
    }
}