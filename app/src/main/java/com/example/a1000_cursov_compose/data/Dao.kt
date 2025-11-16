package com.example.a1000_cursov_compose.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.domain.classes.FavoriteCourse

@Dao
interface Dao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourse(course: FavoriteCourse)

    @Query("SELECT * FROM favoriteCourses")
    suspend fun grtFavoriteCourses(): List<FavoriteCourse>

    @Query("DELETE FROM favoriteCourses WHERE id = :id")
    suspend fun deleteCourse(id:Int)

}