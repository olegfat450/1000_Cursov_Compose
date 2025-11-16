package com.example.a1000_cursov_compose.domain

import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.domain.classes.FavoriteCourse
import com.example.a1000_cursov_compose.ui_.navigation.AppDestination

interface Repository {

   suspend fun getCourses(): List<CourseX>

   suspend fun getFavoriteCourses(): List<FavoriteCourse>

   suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourse)

   suspend fun deleteCourse(id: Int)
}