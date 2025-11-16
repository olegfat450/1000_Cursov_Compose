package com.example.a1000_cursov_compose.data

import com.example.a1000_cursov.domain.Course
import retrofit2.http.GET
import retrofit2.http.PATCH
import retrofit2.http.Query

interface CourseApi {

    @GET("u/0/uc?id=15arTK7XT2b7Yv4BJsmDctA4Hg-BbS8-q&e xport=download")
    suspend fun getCourses(
    ): Course
}