package com.example.movieapp.presentation.login

data class LoginUiState(
    var phoneNumber: String ="",
    var password: String ="",
    var errorMessage: String? ="",
    var isLoggedIn: Boolean = false
)