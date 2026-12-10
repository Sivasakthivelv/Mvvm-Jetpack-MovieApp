package com.example.movieapp.presentation.navagation

import android.graphics.drawable.Icon
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable

@Composable
fun BottomNavigation(currentRoute: String?, onNavigate: (String) -> Unit){
    val items = listOf(
        Screens.Home,
        Screens.Search,
        Screens.Profile
    )

    NavigationBar {
        items.forEach { screen ->
            val selected = currentRoute == screen.route

            NavigationBarItem(
                selected = selected,
                onClick = {
                    onNavigate(screen.route)
                },
                icon = {
                    when(screen){
                        Screens.Home -> Icon(Icons.Default.Home, contentDescription = "Home")
                        Screens.Profile -> Icon(Icons.Default.Person, contentDescription = "Profile")
                        Screens.Search -> Icon(Icons.Default.Search, contentDescription = "Search")
                        else -> Unit
                    }
                },
                label = {
                    Text(screen.route.replaceFirstChar { it.uppercase() })
                }
            )
        }
    }

}