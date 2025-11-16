package com.example.a1000_cursov_compose.ui_.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.a1000_cursov.domain.CourseX
import com.example.a1000_cursov_compose.ui_.MainViewModel
import com.example.a1000_cursov_compose.ui_.screens.AccountScreen
import com.example.a1000_cursov_compose.ui_.screens.CourseScreen
import com.example.a1000_cursov_compose.ui_.screens.FavoriteScreen
import com.example.a1000_cursov_compose.ui_.screens.HomeScreen
import com.example.a1000_cursov_compose.ui_.screens.start.StartScreen


@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier, viewModel: MainViewModel) {

    var course: CourseX? = null

    NavHost(navController = navController, startDestination = AppDestination.Start.route) {

        composable(AppDestination.Home.route) {
            HomeScreen(modifier, viewModel, onClick = {
                course = it
                navController.navigate(
                    route = AppDestination.Course.route
                )
            })
        }

        composable(AppDestination.Favorite.route) {
            FavoriteScreen(modifier, viewModel, {
                course = it
                navController.navigate(
                    AppDestination.Course.route
                ) {

                }
            })
        }
        composable(AppDestination.Account.route) { AccountScreen() }
        composable(AppDestination.Start.route) {
            StartScreen({
                navController.navigate(AppDestination.Home.route)
                { popUpTo (navController.graph.startDestinationId) {inclusive = true}
                }

            } )
        }
        composable(AppDestination.Course.route) {
            CourseScreen(
                course = course!!, viewModel = viewModel,
                onBackClick = { navController.popBackStack() })

        }
    }
}