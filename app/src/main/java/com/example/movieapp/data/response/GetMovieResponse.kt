package com.example.movieapp.data.response

data class GetMovieResponse(
    val Response: String,
    val Search: List<Search>,
    val totalResults: String
)