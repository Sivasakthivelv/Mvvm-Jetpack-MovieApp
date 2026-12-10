package com.example.movieapp.data.repository

import com.example.movieapp.BuildConfig
import com.example.movieapp.data.remote.ApiService
import com.example.movieapp.domain.model.GetMovie
import com.example.movieapp.domain.model.Resource
import com.example.movieapp.domain.repository.MovieRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import okhttp3.Dispatcher
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val apiService: ApiService
): MovieRepository {
    override fun getMovies(search: String): Flow<Resource<List<GetMovie>>> =flow {
        emit(Resource.Loading)
        try {
            val response = apiService.getMovies(apikey = BuildConfig.OMDB_API_KEY,search = search)
            if (response.Response == "True"){
               val movie = response.Search.map { it ->
                   GetMovie(
                       Poster = it.Poster,
                       Title = it.Title,
                       Type = it.Type,
                       Year = it.Year,
                       imdbID = it.imdbID
                   )
               }
                emit(Resource.Success(movie))
            }else{
                emit(Resource.Error("Movie not found"))
            }
        }catch (e: Exception){
            emit(Resource.Error(e.message ?: "something went wrong"))
        }
    }.flowOn(Dispatchers.IO)
}


