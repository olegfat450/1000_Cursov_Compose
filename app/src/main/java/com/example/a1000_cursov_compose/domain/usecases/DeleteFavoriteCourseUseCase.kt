package com.example.a1000_cursov_compose.domain.usecases

import com.example.a1000_cursov_compose.domain.Repository

class DeleteFavoriteCourseUseCase(val repository: Repository) {

    suspend fun execute(id: Int) = repository.deleteCourse(id)
}