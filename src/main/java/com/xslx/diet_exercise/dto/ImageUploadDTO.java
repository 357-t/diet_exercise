package com.xslx.diet_exercise.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class ImageUploadDTO {
    private MultipartFile image;
    private Long targetId;
    private String type; // "food" 或 "recipe"
}