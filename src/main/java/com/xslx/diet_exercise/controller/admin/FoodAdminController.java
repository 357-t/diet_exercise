package com.xslx.diet_exercise.controller.admin;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.service.FoodLibraryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/admin/food")
@CrossOrigin
public class FoodAdminController {

    @Autowired
    private FoodLibraryService foodLibraryService;

    @Value("${file.upload-dir:uploads/}")
    private String uploadDir;

    // 获取全部食物
    @GetMapping("/list")
    public Result<List<FoodLibrary>> list() {
        try {
            List<FoodLibrary> list = foodLibraryService.list();
            log.info("获取食物列表成功，数量: {}", list.size());
            return Result.success(list);
        } catch (Exception e) {
            log.error("获取食物列表失败: {}", e.getMessage());
            return Result.error("获取食物列表失败");
        }
    }

    // 新增食物
    @PostMapping("/create")
    public Result<String> create(@RequestBody FoodLibrary food) {
        try {
            food.setStatus(1);
            food.setCreatedAt(LocalDateTime.now());
            food.setUpdatedAt(LocalDateTime.now());

            boolean ok = foodLibraryService.save(food);
            if (ok) {
                log.info("添加食物成功: {}", food.getName());
                return Result.success("添加成功");
            } else {
                return Result.fail("添加失败");
            }
        } catch (Exception e) {
            log.error("添加食物失败: {}", e.getMessage());
            return Result.error("添加失败: " + e.getMessage());
        }
    }

    // 修改食物信息
    @PutMapping("/update")
    public Result<String> update(@RequestBody FoodLibrary food) {
        try {
            food.setUpdatedAt(LocalDateTime.now());
            boolean ok = foodLibraryService.updateById(food);
            if (ok) {
                log.info("更新食物成功: {}", food.getName());
                return Result.success("修改成功");
            } else {
                return Result.fail("修改失败");
            }
        } catch (Exception e) {
            log.error("更新食物失败: {}", e.getMessage());
            return Result.error("修改失败: " + e.getMessage());
        }
    }

    // 删除食物
    @DeleteMapping("/delete/{id}")
    public Result<String> delete(@PathVariable Long id) {
        try {
            boolean ok = foodLibraryService.removeById(id);
            if (ok) {
                log.info("删除食物成功，ID: {}", id);
                return Result.success("删除成功");
            } else {
                return Result.fail("删除失败");
            }
        } catch (Exception e) {
            log.error("删除食物失败: {}", e.getMessage());
            return Result.error("删除失败: " + e.getMessage());
        }
    }

    // 根据ID获取食物详情
    @GetMapping("/detail/{id}")
    public Result<FoodLibrary> detail(@PathVariable Long id) {
        try {
            FoodLibrary food = foodLibraryService.getById(id);
            if (food == null) {
                return Result.fail("未找到该食物");
            }
            return Result.success(food);
        } catch (Exception e) {
            log.error("获取食物详情失败: {}", e.getMessage());
            return Result.error("获取食物详情失败");
        }
    }

    // 图片上传接口
    @PostMapping("/upload")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return Result.error("上传文件不能为空");
            }

            // 检查文件类型
            String contentType = file.getContentType();
            if (contentType == null || !contentType.startsWith("image/")) {
                return Result.error("只能上传图片文件");
            }

            // 创建上传目录 - 使用项目根目录下的uploads文件夹
            String projectRoot = System.getProperty("user.dir");
            String absoluteUploadDir = projectRoot + File.separator + uploadDir;

            File uploadDirectory = new File(absoluteUploadDir);
            if (!uploadDirectory.exists()) {
                boolean created = uploadDirectory.mkdirs();
                if (!created) {
                    log.error("无法创建上传目录: {}", absoluteUploadDir);
                    return Result.error("无法创建上传目录");
                }
                log.info("创建上传目录: {}", absoluteUploadDir);
            }

            // 生成唯一文件名
            String originalFilename = file.getOriginalFilename();
            String fileExtension = "";
            if (originalFilename != null && originalFilename.contains(".")) {
                fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
            }
            String newFilename = UUID.randomUUID().toString() + fileExtension;

            // 保存文件
            File destFile = new File(uploadDirectory, newFilename);

            log.info("尝试保存文件到: {}", destFile.getAbsolutePath());

            file.transferTo(destFile);

            // 返回相对路径，便于前端访问
            String fileUrl = "/uploads/" + newFilename;
            log.info("图片上传成功: {}", fileUrl);
            return Result.success(fileUrl);

        } catch (IOException e) {
            log.error("图片上传失败: {}", e.getMessage());
            return Result.error("图片上传失败: " + e.getMessage());
        } catch (Exception e) {
            log.error("图片上传异常: {}", e.getMessage());
            return Result.error("图片上传异常: " + e.getMessage());
        }
    }
}