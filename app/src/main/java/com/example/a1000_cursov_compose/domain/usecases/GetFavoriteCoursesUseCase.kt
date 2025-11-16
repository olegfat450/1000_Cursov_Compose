package com.example.a1000_cursov_compose.domain.usecases

import com.example.a1000_cursov_compose.data.RepositoryImpl
import com.example.a1000_cursov_compose.domain.Repository

class GetFavoriteCoursesUseCase(val repository: Repository) {
   suspend fun execute() = repository.getFavoriteCourses()
}