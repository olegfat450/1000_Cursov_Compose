package com.example.a1000_cursov_compose.data

import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.domain.Repository
import com.example.a1000_cursov_compose.domain.classes.FavoriteCourse
import javax.inject.Inject

class RepositoryImpl @Inject constructor(val courseDb: CourseDb,val courseApi: CourseApi): Repository {
    override suspend fun getCourses(): List<CourseX> {
        return courseApi.getCourses().courses
    }

    override suspend fun getFavoriteCourses(): List<FavoriteCourse> {
        return courseDb.dao().grtFavoriteCourses()

    }

    override suspend fun insertFavoriteCourse(favoriteCourse: FavoriteCourse) {
        return courseDb.dao().insertCourse(favoriteCourse)
    }

    override suspend fun deleteCourse(id: Int) {
        return courseDb.dao().deleteCourse(id)
    }
}