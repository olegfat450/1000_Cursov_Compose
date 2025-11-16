package com.example.a1000_cursov_compose.domain.modules

import com.example.a1000_cursov_compose.data.CourseApi
import com.example.a1000_cursov_compose.data.CourseDb
import com.example.a1000_cursov_compose.data.RepositoryImpl
import com.example.a1000_cursov_compose.domain.usecases.DeleteFavoriteCourseUseCase
import com.example.a1000_cursov_compose.domain.usecases.GetCoursesUseCase
import com.example.a1000_cursov_compose.domain.usecases.GetFavoriteCoursesUseCase
import com.example.a1000_cursov_compose.domain.usecases.InsertFavoriteCourseUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent


@Module
@InstallIn(ViewModelComponent::class)
class Module {
@Provides
    fun provideRepositoryImpl(db : CourseDb,courseApi: CourseApi) = RepositoryImpl(db,courseApi)

  @Provides
  fun provideGetCoursesUseCase(repository: RepositoryImpl) = GetCoursesUseCase(repository)

    @Provides
    fun provideGetFavoriteCoursesUseCase(repository: RepositoryImpl) = GetFavoriteCoursesUseCase(repository)

    @Provides
    fun provideInsertFavoriteCourse(repository: RepositoryImpl) = InsertFavoriteCourseUseCase(repository)


   @Provides
   fun provideDeleteFavoriteCourse(repository: RepositoryImpl) = DeleteFavoriteCourseUseCase(repository)
}