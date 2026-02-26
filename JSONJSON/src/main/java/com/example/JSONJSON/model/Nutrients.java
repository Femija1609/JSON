package com.example.JSONJSON.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@JsonIgnoreProperties(ignoreUnknown = true)
@Embeddable
public class Nutrients {

    @Column(name = "calories")
    private String calories;

    @Column(name = "carbohydrate_content")
    private String carbohydrateContent;

    @Column(name = "protein_content")
    private String proteinContent;

    @Column(name = "fat_content")
    private String fatContent;


    public String getCalories() {
        return calories;
    }

    public String getCarbohydrateContent() {
        return carbohydrateContent;
    }

    public String getProteinContent() {
        return proteinContent;
    }

    public String getFatContent() {
        return fatContent;
    }

    public void setCalories(String calories) {
        this.calories = calories;
    }

    public void setCarbohydrateContent(String carbohydrateContent) {
        this.carbohydrateContent = carbohydrateContent;
    }

    public void setProteinContent(String proteinContent) {
        this.proteinContent = proteinContent;
    }

    public void setFatContent(String fatContent) {
        this.fatContent = fatContent;
    }
}