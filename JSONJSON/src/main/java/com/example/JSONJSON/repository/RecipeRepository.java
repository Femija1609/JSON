package com.example.JSONJSON.repository;

import com.example.JSONJSON.model.Recipe;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RecipeRepository extends JpaRepository<Recipe, Long> {

    List<Recipe> findAllByOrderByRatingDesc(Pageable pageable);
}