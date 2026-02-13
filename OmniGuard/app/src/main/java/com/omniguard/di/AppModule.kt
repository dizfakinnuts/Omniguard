package com.omniguard.di

import android.content.Context
import androidx.room.Room
import com.omniguard.data.AppDatabase
import com.omniguard.data.TaskDao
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
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "omniguard_database"
        ).fallbackToDestructiveMigration()
         .build()
    }

    @Provides
    fun provideTaskDao(database: AppDatabase): TaskDao {
        return database.taskDao()
    }

    @Provides
    @Singleton
    fun provideAlarmScheduler(@ApplicationContext context: Context): com.omniguard.feature.alarm.AlarmScheduler {
        return com.omniguard.feature.alarm.AndroidAlarmScheduler(context)
    }
}
