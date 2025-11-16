package com.example.a1000_cursov_compose.ui_

import android.content.Context
import android.util.Log
import android.widget.Toast
import androidx.compose.ui.platform.LocalGraphicsContext
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.domain.classes.FavoriteCourse
import com.example.a1000_cursov_compose.domain.usecases.DeleteFavoriteCourseUseCase
import com.example.a1000_cursov_compose.domain.usecases.GetCoursesUseCase
import com.example.a1000_cursov_compose.domain.usecases.GetFavoriteCoursesUseCase
import com.example.a1000_cursov_compose.domain.usecases.InsertFavoriteCourseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.launch
import java.lang.Exception
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    @ApplicationContext val context: Context,
    val getCoursesUseCase: GetCoursesUseCase,
    val getFavoriteCoursesUseCase: GetFavoriteCoursesUseCase,
    val insertFavoriteCourseUseCase: InsertFavoriteCourseUseCase,
    val deleteFavoriteCourseUseCase: DeleteFavoriteCourseUseCase
) : ViewModel() {

    var data = MutableLiveData<List<CourseX>>()
    val progress = MutableLiveData(false)
    var favoriteCourse: List<FavoriteCourse>? = null

    init {
        getCourses()
    }

    fun getCourses() {
        viewModelScope.launch {
            progress.value = true
            try {
                val data_ = getCoursesUseCase.execute()
                favoriteCourse = getFavoriteCoursesUseCase.execute()



                data_.forEach {
                    it.hasLike = false
                    favoriteCourse?.forEach { favoriteCourse ->


                        if (favoriteCourse.id == it.id) {
                            it.hasLike = true
                        }
                    }
                }
                data.postValue(data_)

            } catch (e: Exception) {
                Toast.makeText(context, "${e}", Toast.LENGTH_LONG).show()
            }
            progress.value = false
        }
    }

    fun addToFavorite(course: CourseX) {
        data.value =
            data.value?.map { if (it.id == course.id) it.copy(hasLike = !it.hasLike) else it }
        if (!course.hasLike) insertFavoriteCourse(FavoriteCourse(course.id)) else deleteFavoriteCourse(
            course.id
        )

    }

    fun sort() {
        data.value = data.value?.sortedBy { it.publishDate.reversed() }
    }

    fun insertFavoriteCourse(favoriteCourse: FavoriteCourse) =
        viewModelScope.launch { insertFavoriteCourseUseCase.execute(favoriteCourse) }

    fun deleteFavoriteCourse(id: Int) =
        viewModelScope.launch { deleteFavoriteCourseUseCase.execute(id) }


}