package com.example.movieapp.data.remote

import com.example.movieapp.data.response.GetMovieResponse
import okhttp3.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("?")
    suspend fun getMovies(
        @Query("apikey") apikey: String,
        @Query("s") search: String
    ):GetMovieResponse

}