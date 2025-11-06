package com.xslx.diet_exercise.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.xslx.diet_exercise.domain.Recipes;
import com.xslx.diet_exercise.mapper.RecipesMapper;
import com.xslx.diet_exercise.service.RecipesService;
import org.springframework.stereotype.Service;

@Service
public class RecipesServiceImpl extends ServiceImpl<RecipesMapper, Recipes> implements RecipesService {
}
