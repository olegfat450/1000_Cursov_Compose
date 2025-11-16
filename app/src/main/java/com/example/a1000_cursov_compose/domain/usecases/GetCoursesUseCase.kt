package com.example.a1000_cursov_compose.domain.usecases

import com.example.a1000_cursov_compose.domain.Repository

class GetCoursesUseCase(val repository: Repository) {
   suspend fun execute() = repository.getCourses()
}