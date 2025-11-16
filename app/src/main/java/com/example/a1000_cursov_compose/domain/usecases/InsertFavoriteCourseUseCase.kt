package com.example.a1000_cursov_compose.domain.usecases

import com.example.a1000_cursov_compose.domain.Repository
import com.example.a1000_cursov_compose.domain.classes.FavoriteCourse

class InsertFavoriteCourseUseCase(val repository: Repository) {
    suspend fun execute(favoriteCourse: FavoriteCourse) = repository.insertFavoriteCourse(favoriteCourse)
}