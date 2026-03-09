package com.amira.meals.domain.useCase

import com.amira.meals.domain.model.CategoryResponse
import com.amira.meals.domain.repository.MealsRepository

class GetMealsUseCase(private val mealsRepo: MealsRepository) {
    suspend operator fun invoke(): CategoryResponse {
        return mealsRepo.getRemoteMeals()
    }
}