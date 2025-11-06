package com.xslx.diet_exercise.utils;

import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.service.RecipesService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Component
public class TestImageInitializer {
    
    @Autowired
    private RecipesService recipesService;
    
    // @PostConstruct  // 取消注释来运行这个方法
    public void initTestImages() {
        System.out.println("开始为食谱生成测试图片...");
        
        List<Recipes> recipes = recipesService.list();
        for (Recipes recipe : recipes) {
            if (recipe.getImageUrl() == null) {
                try {
                    // 生成测试图片
                    byte[] imageData = generateTestImage(recipe.getName());
                    
                    // 保存图片文件
                    String fileName = "recipe_" + recipe.getId() + ".png";
                    java.nio.file.Files.write(
                        java.nio.file.Paths.get("uploads/images/" + fileName), 
                        imageData
                    );
                    
                    // 更新数据库
                    recipe.setImageUrl("recipes/" + fileName);
                    recipesService.updateById(recipe);
                    
                    System.out.println("为食谱 '" + recipe.getName() + "' 生成图片: " + fileName);
                    
                } catch (Exception e) {
                    System.err.println("为食谱 " + recipe.getId() + " 生成图片失败: " + e.getMessage());
                }
            }
        }
        
        System.out.println("测试图片生成完成！");
    }
    
    private byte[] generateTestImage(String recipeName) throws Exception {
        int width = 300;
        int height = 200;
        
        BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = image.createGraphics();
        
        // 设置背景色
        g2d.setColor(new Color(240, 240, 240));
        g2d.fillRect(0, 0, width, height);
        
        // 绘制边框
        g2d.setColor(new Color(200, 200, 200));
        g2d.drawRect(0, 0, width - 1, height - 1);
        
        // 绘制标题
        g2d.setColor(new Color(100, 100, 100));
        g2d.setFont(new Font("Arial", Font.BOLD, 16));
        
        // 居中显示食谱名称
        FontMetrics fm = g2d.getFontMetrics();
        int textWidth = fm.stringWidth(recipeName);
        int x = (width - textWidth) / 2;
        int y = height / 2;
        
        g2d.drawString(recipeName, x, y);
        
        // 绘制副标题
        g2d.setFont(new Font("Arial", Font.PLAIN, 12));
        g2d.drawString("食谱图片", (width - 60) / 2, y + 20);
        
        g2d.dispose();
        
        // 转换为字节数组
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        javax.imageio.ImageIO.write(image, "png", baos);
        return baos.toByteArray();
    }
}