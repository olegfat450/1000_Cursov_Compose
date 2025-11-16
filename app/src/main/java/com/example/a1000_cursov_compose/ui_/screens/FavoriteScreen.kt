package com.example.a1000_cursov_compose.ui_.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.ui_.MainViewModel
import com.example.a1000_cursov_compose.ui_.screens.components.CourseItem
import com.example.a1000_cursov_compose.ui_.screens.components.DrawHead

@Composable
fun FavoriteScreen(modifier: Modifier, viewModel: MainViewModel, onClick: (CourseX) -> Unit) {

    val data = viewModel.data.observeAsState(emptyList()).value.filter { it.hasLike == true }


    if (data.isEmpty()) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {

            Text(text = "В избранном пусто")
        }
    }

    Column(modifier = modifier.padding(start = 16.dp, end = 16.dp)) {

        DrawHead { viewModel.sort() }

        LazyColumn() {

            items(data, key = {it.id}) {

                CourseItem(
                    it,
                    onHasLikeClick = { viewModel.addToFavorite(course = it) },
                    onCourseClick = { onClick(it) })


            }

        }
    }

}