package com.example.movieapp.presentation.navagation

sealed class Screens(val route: String) {
    data object Login: Screens("login")
    data object Home: Screens("home")
    data object Search: Screens("search")
    data object Profile: Screens("profile")
}