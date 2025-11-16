package com.example.a1000_cursov_compose.domain.classes

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favoriteCourses")
data class FavoriteCourse (

    @PrimaryKey(autoGenerate = true)
    val id: Int

)