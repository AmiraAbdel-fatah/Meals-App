package com.amira.mealsapp.di


import com.amira.meals.data.remote.ApiService
import com.amira.meals.data.repo.MealsRepoImpl
import com.amira.meals.domain.repository.MealsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent


@Module
@InstallIn(SingletonComponent::class)

object RepoModule {

    @Provides
    fun provideRepo(apiService: ApiService): MealsRepository {
        return MealsRepoImpl(apiService)

    }
}