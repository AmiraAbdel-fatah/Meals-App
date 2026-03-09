package com.amira.meals.data.repo

import com.amira.meals.data.remote.ApiService
import com.amira.meals.domain.model.CategoryResponse
import com.amira.meals.domain.repository.MealsRepository

class MealsRepoImpl(private val apiService: ApiService) : MealsRepository {
    override suspend fun getRemoteMeals(): CategoryResponse {
        return apiService.getMeals()
    }
}