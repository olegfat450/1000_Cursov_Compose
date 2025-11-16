package com.example.a1000_cursov_compose.ui_.navigation

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.a1000_cursov_compose.R

@Composable
fun BottomNavigation(navController: NavController, currentRoute: String?) {

    val itemsNavRoutes = listOf(
        AppDestination.Home,
        AppDestination.Favorite,
        AppDestination.Account
    )
    NavigationBar(containerColor = colorResource(R.color.darkGray)) {

        itemsNavRoutes.forEach {
            NavigationBarItem(
                icon = {
                    Icon(
                        painterResource(it.icon),
                        modifier = Modifier.size(24.dp),
                        contentDescription = ""
                    )
                },
                selected = currentRoute == it.route,
                label = { Text(text = it.title) },
                onClick = {
                    navController.navigate(it.route)
                    {
                        popUpTo(navController.graph.startDestinationId) { saveState = true}
                        launchSingleTop = true

                        restoreState = true
                    }
                }, colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = colorResource(R.color.green),
                    selectedTextColor = colorResource(R.color.green),
                    unselectedIconColor = Color.White,
                    unselectedTextColor = Color.White
                )
            )

        }
    }
}