package com.amira.mealsapp.di

import com.amira.meals.domain.repository.MealsRepository
import com.amira.meals.domain.useCase.GetMealsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideUseCase(mealRepo: MealsRepository): GetMealsUseCase {
        return GetMealsUseCase(mealRepo)
    }


}