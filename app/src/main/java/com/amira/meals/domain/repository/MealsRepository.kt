package com.amira.meals.domain.repository

import com.amira.meals.domain.model.CategoryResponse

interface MealsRepository {

    suspend fun getRemoteMeals(): CategoryResponse

}