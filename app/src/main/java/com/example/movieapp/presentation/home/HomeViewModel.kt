package com.example.movieapp.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.movieapp.domain.model.Resource
import com.example.movieapp.domain.usecase.GetMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(val getMoviesUseCase: GetMoviesUseCase) : ViewModel() {
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    fun loadInitialMovies() {
        viewModelScope.launch {
            getMoviesUseCase("Movies").collect { result ->
                when (result) {
                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(
                                horizontalError = result.message,
                                isHorizontalLoading = false
                            )
                        }

                    }

                    Resource.Loading -> _uiState.update {
                        it.copy(isHorizontalLoading = true, horizontalError = null)
                    }

                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                horizontalMovies = result.data,
                                isHorizontalLoading = false,
                                verticalError = null
                            )
                        }
                    }

                }
            }
        }
    }

    fun LoadRecommendedMovie() {
        viewModelScope.launch {
            getMoviesUseCase("Batman").collect { result ->
                when (result) {
                    is Resource.Error -> {
                        _uiState.update {
                            it.copy(
                                isVerticalLoading = false,
                                verticalError = result.message
                            )
                        }
                    }

                    Resource.Loading -> _uiState.update {
                        it.copy(
                            isVerticalLoading = true,
                            verticalError = null
                        )
                    }

                    is Resource.Success -> {
                        _uiState.update {
                            it.copy(
                                isVerticalLoading = false,
                                verticalMovies = result.data
                            )
                        }
                    }
                }
            }
        }

    }
}