package com.example.a1000_cursov_compose.ui_.screens

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.ui_.MainViewModel
import com.example.a1000_cursov_compose.ui_.screens.components.DrawHead
import com.example.a1000_cursov_compose.ui_.screens.components.CourseItem
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState


@Composable
fun HomeScreen(modifier: Modifier, viewModel: MainViewModel, onClick: (CourseX) -> Unit) {


    val data by viewModel.data.observeAsState(emptyList())
    val progress = viewModel.progress.observeAsState(false).value
    val swipRefresh = rememberSwipeRefreshState(isRefreshing = false)


    Column(modifier = modifier.padding(start = 16.dp, end = 16.dp)) {

        DrawHead() { viewModel.sort() }

        if (progress) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) { CircularProgressIndicator() }
        }

        SwipeRefresh(state = swipRefresh, onRefresh = { viewModel.getCourses() }) {
            LazyColumn(modifier = Modifier.padding(top = 10.dp)) {

                items(data, key = {it.id}) {

                    CourseItem(
                        it,
                        onHasLikeClick = { viewModel.addToFavorite(it) },
                        onCourseClick = { onClick(it) })


                }
            }
        }
    }

}