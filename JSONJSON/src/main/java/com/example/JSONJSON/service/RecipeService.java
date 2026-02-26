package com.example.JSONJSON.service;

import com.example.JSONJSON.model.Recipe;
import com.example.JSONJSON.repository.RecipeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecipeService {

    @Autowired
    private RecipeRepository recipeRepository;

    public Recipe saveRecipe(Recipe recipe) {

        if (recipe.getPrepTime() == null || recipe.getCookTime() == null) {
            throw new RuntimeException("prep_time and cook_time are required");
        }

        recipe.setTotalTime(recipe.getPrepTime() + recipe.getCookTime());

        return recipeRepository.save(recipe);
    }

    public List<Recipe> getTopRecipes(int limit) {
        Pageable pageable = PageRequest.of(0, limit);
        return recipeRepository.findAllByOrderByRatingDesc(pageable);
    }
}

