package com.example.isalmi.di

import android.content.Context
import com.example.isalmi.app_repo.AppRepo
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideAppRepo(@ApplicationContext context: Context): AppRepo {
        return AppRepo(context)
    }
}