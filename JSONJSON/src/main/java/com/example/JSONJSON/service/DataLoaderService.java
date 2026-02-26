package com.example.JSONJSON.service;

import com.example.JSONJSON.model.Recipe;
import com.example.JSONJSON.repository.RecipeRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.Map;

@Service
public class DataLoaderService {

    @Autowired
    private RecipeRepository recipeRepository;

    @PostConstruct
    public void loadJsonData() {
        try {

            if (recipeRepository.count() > 0) {
                System.out.println("Data already exists. Skipping JSON load.");
                return;
            }

            ObjectMapper mapper = new ObjectMapper();

            InputStream inputStream =
                    getClass().getResourceAsStream("/US_recipes_null.json");

            Map<String, Recipe> recipes = mapper.readValue(inputStream,
                            new TypeReference<Map<String, Recipe>>() {});

            for (Recipe recipe : recipes.values()) {

                if (recipe.getPrepTime() != null &&
                        recipe.getCookTime() != null) {
                    recipe.setTotalTime(
                            recipe.getPrepTime() + recipe.getCookTime());
                }

                recipeRepository.save(recipe);
            }

            System.out.println("JSON Data Loaded Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}