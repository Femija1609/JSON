package com.example.JSONJSON.controller;

import com.example.JSONJSON.model.Recipe;
import com.example.JSONJSON.service.RecipeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/recipes")
public class RecipeController {

    @Autowired
    private RecipeService recipeService;

    @PostMapping
    public ResponseEntity<?> createRecipe(@RequestBody Recipe recipe) {

        if (recipe.getTitle() == null ||
                recipe.getCuisine() == null ||
                recipe.getPrepTime() == null ||
                recipe.getCookTime() == null) {

            return ResponseEntity.badRequest()
                    .body("title, cuisine, prep_time, cook_time required");
        }

        Recipe savedRecipe = recipeService.saveRecipe(recipe);

        return ResponseEntity.ok(savedRecipe);
    }


    @GetMapping("/top")
    public ResponseEntity<?> getTopRecipes(@RequestParam(defaultValue = "5") int limit) {

        List<Recipe> recipes = recipeService.getTopRecipes(limit);

        Map<String, Object> response = new HashMap<>();
        response.put("data", recipes);

        return ResponseEntity.ok(response);
    }
}