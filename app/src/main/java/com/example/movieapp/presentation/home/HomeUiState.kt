package com.example.movieapp.presentation.home

import com.example.movieapp.domain.model.GetMovie

data class HomeUiState(

    val verticalMovies: List<GetMovie> = emptyList(),

    val horizontalMovies: List<GetMovie> = emptyList(),

    val isVerticalLoading: Boolean = false,

    val isHorizontalLoading: Boolean = false,

    val verticalError: String? = null,

    val horizontalError: String? = null,

    val loadButtonVisibility: Boolean = false
)