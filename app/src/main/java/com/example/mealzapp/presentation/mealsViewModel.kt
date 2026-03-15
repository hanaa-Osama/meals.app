package com.example.mealzapp.presentation
import android.util.Log
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch
import androidx.lifecycle.ViewModel
import com.example.meals_app.Data.repo.MealsRepoImp
import com.example.meals_app.Domain.usecase.GetMeals
import com.example.mealzapp.di.MealsRetrofitInstance
import androidx.lifecycle.MutableLiveData
import com.example.meals_app.Domain.entity.CategoryResponse


class MealsViewModel : ViewModel() {

    private val repo = MealsRepoImp(MealsRetrofitInstance.mealsApi)
    private val getMealsUseCase = GetMeals(repo)

    val mealsLiveData = MutableLiveData<CategoryResponse>()

    fun getMeals() {
        viewModelScope.launch {
            try {
                val response = getMealsUseCase.invoke()
                mealsLiveData.value = response
            } catch (e: Exception) {
                Log.e("MealsViewModel", "Error fetching meals: ${e.message}")
            }
        }
    }
}