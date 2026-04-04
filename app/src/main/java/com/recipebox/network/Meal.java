package com.recipebox.network;

import com.google.gson.annotations.SerializedName;

public class Meal {

    @SerializedName("idMeal")
    private String id;

    @SerializedName("strMeal")
    private String name;

    @SerializedName("strMealThumb")
    private String thumbnail;

    @SerializedName("strInstructions")
    private String instructions;

    @SerializedName("strIngredient1")
    private String ingredient1;
    @SerializedName("strIngredient2")
    private String ingredient2;
    @SerializedName("strIngredient3")
    private String ingredient3;
    @SerializedName("strIngredient4")
    private String ingredient4;
    @SerializedName("strIngredient5")
    private String ingredient5;

    public String getId() { return id; }
    public String getName() { return name; }
    public String getThumbnail() { return thumbnail; }
    public String getInstructions() { return instructions; }
    public String getIngredient1() { return ingredient1; }
    public String getIngredient2() { return ingredient2; }
    public String getIngredient3() { return ingredient3; }
    public String getIngredient4() { return ingredient4; }
    public String getIngredient5() { return ingredient5; }
}