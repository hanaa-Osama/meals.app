package com.example.meals_app.Domain.repo

import com.example.meals_app.Domain.entity.CategoryResponse

interface MealsRepo {
    suspend fun getMealsFromRemote(): CategoryResponse
}