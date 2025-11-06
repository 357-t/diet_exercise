//package com.xslx.diet_exercise.controller.user;
//
//import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
//import com.xslx.diet_exercise.common.Result;
//
//import com.xslx.diet_exercise.domain.FoodLibrary;
//import com.xslx.diet_exercise.service.FoodLibraryService;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.List;
//
//@RestController
//@RequestMapping("/api/user/food")
//public class FoodUserController {
//
//    @Autowired
//    private FoodLibraryService foodLibraryService;
//
//    // 用户端：查看所有启用的食物
//    @GetMapping("/list")
//    public Result<List<FoodLibrary>> list() {
//        List<FoodLibrary> list = foodLibraryService.list(
//                new QueryWrapper<FoodLibrary>().eq("status", 1)
//        );
//        return Result.success(list);
//    }
//
//    // 用户端：查看某个食物的详细信息
//    @GetMapping("/detail/{id}")
//    public Result<FoodLibrary> detail(@PathVariable Long id) {
//        FoodLibrary food = foodLibraryService.getById(id);
//        if (food == null) {
//            return Result.fail("未找到该食物");
//        }
//        return Result.success(food);
//    }
//}
package com.xslx.diet_exercise.controller.user;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.xslx.diet_exercise.common.Result;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.service.FoodLibraryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/user/food")
@CrossOrigin
public class FoodUserController {

    @Autowired
    private FoodLibraryService foodLibraryService;

    // 用户端：查看所有启用的食物
    @GetMapping("/list")
    public Result<List<FoodLibrary>> list() {
        try {
            List<FoodLibrary> list = foodLibraryService.list(
                    new QueryWrapper<FoodLibrary>().eq("status", 1)
            );
            log.info("用户获取启用食物列表成功，数量: {}", list.size());
            return Result.success(list);
        } catch (Exception e) {
            log.error("用户获取食物列表失败: {}", e.getMessage());
            return Result.error("获取食物列表失败");
        }
    }

    // 用户端：查看某个食物的详细信息
    @GetMapping("/detail/{id}")
    public Result<FoodLibrary> detail(@PathVariable Long id) {
        try {
            FoodLibrary food = foodLibraryService.getById(id);
            if (food == null) {
                return Result.fail("未找到该食物");
            }
            return Result.success(food);
        } catch (Exception e) {
            log.error("用户获取食物详情失败: {}", e.getMessage());
            return Result.error("获取食物详情失败");
        }
    }
}