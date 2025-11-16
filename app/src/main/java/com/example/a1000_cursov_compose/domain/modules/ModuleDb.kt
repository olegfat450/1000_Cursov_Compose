package com.example.a1000_cursov_compose.domain.modules

import android.app.Application
import androidx.room.Room
import com.example.a1000_cursov_compose.data.CourseDb
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)

object ModuleDb {

    @Provides
    @Singleton
    fun provideCourseDb(app: Application): CourseDb {
        return Room.databaseBuilder(
            app,
            CourseDb::class.java,
            "favorite.db"
        ).build()
    }
}