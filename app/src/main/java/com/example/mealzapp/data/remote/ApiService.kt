package com.example.meals_app.Data.remote

import com.example.meals_app.Domain.entity.CategoryResponse
import retrofit2.http.GET

interface ApiService {
    @GET("categories.php")
    suspend fun getMeals(): CategoryResponse
}

