package com.example.retrofit2demo.api;

import com.example.retrofit2demo.model.Category;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;

public interface ApiService {

    // Lấy danh sách category từ server
    @GET("appfoods/categories.php")
    Call<List<Category>> getCategories();
}