package com.example.movieapp.domain.usecase

import com.example.movieapp.domain.model.GetMovie
import com.example.movieapp.domain.model.Resource
import com.example.movieapp.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetMoviesUseCase @Inject constructor(
    private val repository: MovieRepository
) {

    operator fun invoke(
        search: String
    ): Flow<Resource<List<GetMovie>>> {

        return repository.getMovies(search)
    }
}