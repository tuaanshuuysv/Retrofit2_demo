package com.example.retrofit2demo.model;

import com.google.gson.annotations.SerializedName;

// Model ánh xạ 1 Category từ JSON
public class Category {

    @SerializedName("id")
    private int id;

    @SerializedName("name")
    private String name;

    // key ảnh trên server có thể là image / img / pic / hinhanh ...
    @SerializedName(value = "image", alternate = {"img", "pic", "hinhanh"})
    private String image;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getImage() {
        return image;
    }
}