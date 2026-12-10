package com.example.movieapp.domain.usecase

import javax.inject.Inject

class LoginUseCase @Inject constructor() {
    operator fun invoke(
        phoneNumber: String,
        password: String
    ): Result<Boolean>{
        if (!phoneNumber.matches(Regex("^[0-9]{10}$"))) {
            return Result.failure(
                IllegalArgumentException(
                    "Phone number must contain exactly 10 digits"
                )
            )
        }

        if (!password.matches(Regex("^[0-9]{6}$"))) {
            return Result.failure(
                IllegalArgumentException(
                    "Password must contain exactly 6 digits"
                )
            )
        }

        return Result.success(true)
    }
}