package com.example.cronometrobasico.di

import android.content.Context
import androidx.room.Room
import com.example.cronometrobasico.room.CronoDataBaseDao
import com.example.cronometrobasico.room.CronosDataBase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun providesCronoDataBase(@ApplicationContext context: Context): CronosDataBase{
        return Room.databaseBuilder(
            context,
            CronosDataBase::class.java, "cronos_db"
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }
    @Singleton
    @Provides
    fun providesCronoDao(cronosDataBase: CronosDataBase): CronoDataBaseDao{
        return cronosDataBase.cronosDao()
    }

}