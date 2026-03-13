package com.ihardanilchanka.sampleapp2.domain.repository

import com.ihardanilchanka.sampleapp2.domain.model.RawMovie

interface MovieRepository {
    suspend fun loadMovieDetail(movieId: Int): RawMovie
    suspend fun loadSimilarMovieList(movieId: Int): List<RawMovie>
    fun getPopularMovieList(): List<RawMovie>
    suspend fun refreshPopularMovieList(): List<RawMovie>
    suspend fun fetchMorePopularMovies(): List<RawMovie>
}
