package com.example.movieapp.domain.repository

import com.example.movieapp.data.response.Search
import com.example.movieapp.domain.model.GetMovie
import com.example.movieapp.domain.model.Resource
import kotlinx.coroutines.flow.Flow


interface MovieRepository {
    fun getMovies(search: String): Flow<Resource<List<GetMovie>>>
}