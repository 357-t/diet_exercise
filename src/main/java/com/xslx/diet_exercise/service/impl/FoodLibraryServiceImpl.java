package com.xslx.diet_exercise.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xslx.diet_exercise.domain.FoodLibrary;
import com.xslx.diet_exercise.mapper.FoodLibraryMapper;
import com.xslx.diet_exercise.service.FoodLibraryService;
import org.springframework.stereotype.Service;

@Service
public class FoodLibraryServiceImpl extends ServiceImpl<FoodLibraryMapper, FoodLibrary> implements FoodLibraryService {
}
