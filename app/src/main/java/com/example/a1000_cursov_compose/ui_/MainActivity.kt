package com.example.a1000_cursov_compose.ui_

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.a1000_cursov_compose.ui_.navigation.AppDestination
import com.example.a1000_cursov_compose.ui_.navigation.AppNavGraph
import com.example.a1000_cursov_compose.ui_.navigation.BottomNavigation
import com.example.a1000_cursov_compose.ui_.theme._1000_Cursov_ComposeTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
       // enableEdgeToEdge()

        setContent {
            val viewModel: MainViewModel = hiltViewModel()

            val navController = rememberNavController()
            _1000_Cursov_ComposeTheme(darkTheme = true) {

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStackEntry?.destination?.route
                val showNavigationBar = currentRoute != AppDestination.Start.route

                Scaffold(modifier = Modifier.fillMaxSize(),
                    bottomBar = { if (showNavigationBar) BottomNavigation(navController,currentRoute) }
                ) { innerPadding ->
                   AppNavGraph(navController = navController, Modifier.padding(innerPadding),viewModel)
                }
            }
        }
    }

}

