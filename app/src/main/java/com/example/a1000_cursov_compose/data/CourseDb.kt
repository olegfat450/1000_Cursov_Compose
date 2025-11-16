package com.example.a1000_cursov_compose.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.a1000_cursov_compose.domain.classes.FavoriteCourse


@Database(entities = [FavoriteCourse::class], version = 1)

abstract class CourseDb : RoomDatabase() {
    abstract fun dao(): Dao
}

