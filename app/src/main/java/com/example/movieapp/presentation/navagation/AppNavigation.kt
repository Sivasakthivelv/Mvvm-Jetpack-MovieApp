package com.example.movieapp.presentation.navagation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.compose.ui.Modifier
import androidx.navigation.compose.composable
import com.example.movieapp.presentation.Profile.ProfileScreen
import com.example.movieapp.presentation.home.HomeScreen
import com.example.movieapp.presentation.login.LoginScreen
import com.example.movieapp.presentation.search.SearchScreen
import androidx.compose.runtime.getValue



@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    val navBackStackEntry by
    navController.currentBackStackEntryAsState()

    val currentRoute = navBackStackEntry?.destination?.route

    val bottomRoutes = listOf(
        Screens.Home.route,
        Screens.Search.route,
        Screens.Profile.route
    )

    Scaffold(
        bottomBar = {

            if (currentRoute in bottomRoutes) {

                BottomNavigation(
                    currentRoute = currentRoute,
                    onNavigate = { route ->

                        navController.navigate(route) {

                            popUpTo(Screens.Home.route) {
                                saveState = true
                            }

                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = Screens.Login.route,
            modifier = Modifier.padding(paddingValues)
        ) {

            composable(Screens.Login.route) {

                LoginScreen(
                    onLoginSuccess = {

                        navController.navigate(Screens.Home.route) {

                            popUpTo(Screens.Login.route) {
                                inclusive = true
                            }

                            launchSingleTop = true
                        }
                    }
                )
            }

            composable(Screens.Home.route) {
                HomeScreen()
            }

            composable(Screens.Search.route) {
                SearchScreen()
            }

            composable(Screens.Profile.route) {
                ProfileScreen()
            }
        }
    }
}
