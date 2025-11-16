package com.example.a1000_cursov_compose.ui_.navigation

import androidx.annotation.DrawableRes
import com.example.a1000_cursov_compose.R

sealed class AppDestination(val route: String, @DrawableRes val icon: Int, val title: String) {
    object Home: AppDestination("home", icon = R.drawable.home_vector, title = "Главнвя")
    object Favorite: AppDestination("favorite", icon = R.drawable.favorite_vector, title = "Избранное")
    object Account: AppDestination("account", icon = R.drawable.person_vector, title = "Аккаунт")
    object Start: AppDestination(route = "start", icon = 0, title = "")
    object Course: AppDestination("course", icon = 0, title = "")
}