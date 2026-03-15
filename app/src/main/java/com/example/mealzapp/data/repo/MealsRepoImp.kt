package com.example.meals_app.Data.repo

import com.example.meals_app.Data.remote.ApiService
import com.example.meals_app.Domain.entity.CategoryResponse
import com.example.meals_app.Domain.repo.MealsRepo

//class MealsRepoImp (val apiService: ApiService): MealsRepo {
//    override fun getMealsFromRemote(): CategoryResponse =apiService.getMeals()
//}


class MealsRepoImp(private val apiService: ApiService) : MealsRepo {

    override suspend fun getMealsFromRemote(): CategoryResponse {
        return apiService.getMeals()
    }

}