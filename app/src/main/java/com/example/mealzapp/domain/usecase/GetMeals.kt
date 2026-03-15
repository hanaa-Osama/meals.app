package com.example.meals_app.Domain.usecase

import com.example.meals_app.Domain.repo.MealsRepo

class GetMeals(private val mealsRepo: MealsRepo) {

    suspend operator fun invoke() = mealsRepo.getMealsFromRemote()

}