package com.example.apptraffic.di

import com.example.traffic.repository.TrafficRepository
import com.example.traffic.repository.TrafficRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object WorkerModule {
    @Provides
    fun provideTrafficRepository(
        impl: TrafficRepositoryImpl
    ): TrafficRepository = impl
}