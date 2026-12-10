package com.example.movieapp.presentation.login

import androidx.lifecycle.ViewModel
import com.example.movieapp.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(private val loginUseCase: LoginUseCase): ViewModel()
{
   val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onPhoneNumberChange(phoneNumber: String){
        _uiState.update {
            it.copy(phoneNumber = phoneNumber, errorMessage = null)
        }

    }
    fun onPasswordChange(password: String){
        _uiState.update {
            it.copy(
                password = password, errorMessage = null
            )
        }
    }
    fun login(){
        val currentState = _uiState.value
        val result = loginUseCase(
            currentState.phoneNumber,
            currentState.password
        )
        result
            .onSuccess {
                _uiState.update {
                    it.copy(
                        isLoggedIn = true,
                        errorMessage = null
                    )
                }
            }
            .onFailure { exception ->
                _uiState.update {
                    it.copy(
                        isLoggedIn = false,
                        errorMessage = exception.message
                    )
                }
            }
    }
}