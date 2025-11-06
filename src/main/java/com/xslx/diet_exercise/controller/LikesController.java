//// LikesController.java
//package com.xslx.diet_exercise.controller;
//
//import com.xslx.diet_exercise.common.Result;
//import com.xslx.diet_exercise.domain.Likes;
//import com.xslx.diet_exercise.service.LikesService;
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.*;
//
//import java.util.Map;
//
//@Slf4j
//@RestController
//@RequestMapping("/api/likes")
//@CrossOrigin
//public class LikesController {
//
//    @Autowired
//    private LikesService likesService;
//
//    /**
//     * 点赞或取消点赞
//     */
//    @PostMapping("/toggle")
//    public Result<Map<String, Object>> toggleLike(@RequestBody Likes like) {
//        try {
//            Map<String, Object> result = likesService.toggleLike(like);
//            return Result.success(result);
//        } catch (Exception e) {
//            log.error("点赞操作失败", e);
//            return Result.error("操作失败");
//        }
//    }
//}