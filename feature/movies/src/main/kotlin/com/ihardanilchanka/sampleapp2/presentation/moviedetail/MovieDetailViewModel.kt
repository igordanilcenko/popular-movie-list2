package com.ihardanilchanka.sampleapp2.presentation.moviedetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ihardanilchanka.sampleapp2.LoadingState.Error
import com.ihardanilchanka.sampleapp2.LoadingState.Loading
import com.ihardanilchanka.sampleapp2.domain.NavigateUpUseCase
import com.ihardanilchanka.sampleapp2.domain.model.Movie
import com.ihardanilchanka.sampleapp2.domain.navigation.ShowMovieDetailUseCase
import com.ihardanilchanka.sampleapp2.domain.usecase.LoadReviewListUseCase
import com.ihardanilchanka.sampleapp2.domain.usecase.MovieUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class MovieDetailViewModel(
    private val movieId: Int,
    private val loadMovieDetailUseCase: MovieUseCase.LoadDetail,
    private val loadSimilarMoviesUseCase: MovieUseCase.LoadSimilar,
    private val loadReviewsUseCase: LoadReviewListUseCase,
    private val goBack: NavigateUpUseCase,
    private val showMovieDetail: ShowMovieDetailUseCase,
) : ViewModel() {

    private val _movieDetailUiState = MutableStateFlow(MovieDetailUiState())
    val movieDetailUiState: StateFlow<MovieDetailUiState>
        get() = _movieDetailUiState.asStateFlow()

    init {
        loadMovieDetail()
    }

    fun onMovieSelected(item: Movie) {
        showMovieDetail(item.id)
    }

    fun onReloadSimilarMoviesClicked() {
        movieDetailUiState.value.movie?.let { loadSimilarMovies(it) } ?: loadMovieDetail()
    }

    fun onReloadReviewsClicked() {
        movieDetailUiState.value.movie?.let { loadReviews(it) } ?: loadMovieDetail()
    }

    fun navigateUp() {
        goBack()
    }

    private fun loadMovieDetail() {
        viewModelScope.launch {
            runCatching {
                loadMovieDetailUseCase(movieId)
            }.onSuccess { movie ->
                _movieDetailUiState.value = _movieDetailUiState.value.copy(movie = movie)
                loadSimilarMovies(movie)
                loadReviews(movie)
            }.onFailure { error ->
                error.printStackTrace()
                _movieDetailUiState.value = _movieDetailUiState.value.copy(
                    similarMoviesUiState = SimilarMoviesUiState(loadingState = Error(error)),
                    reviewsUiState = ReviewsUiState(loadingState = Error(error)),
                )
            }
        }
    }

    private fun loadSimilarMovies(movie: Movie) {
        viewModelScope.launch {
            _movieDetailUiState.value = _movieDetailUiState.value.copy(
                similarMoviesUiState = SimilarMoviesUiState(loadingState = Loading)
            )

            runCatching {
                loadSimilarMoviesUseCase(movie)
            }.onSuccess { result ->
                _movieDetailUiState.value = _movieDetailUiState.value.copy(
                    similarMoviesUiState = SimilarMoviesUiState(similarMovies = result)
                )
            }.onFailure { error ->
                error.printStackTrace()
                _movieDetailUiState.value = _movieDetailUiState.value.copy(
                    similarMoviesUiState = SimilarMoviesUiState(loadingState = Error(error))
                )
            }
        }
    }

    private fun loadReviews(movie: Movie) {
        viewModelScope.launch {
            _movieDetailUiState.value = _movieDetailUiState.value.copy(
                reviewsUiState = ReviewsUiState(loadingState = Loading)
            )

            runCatching {
                loadReviewsUseCase(movie)
            }.onSuccess { reviews ->
                _movieDetailUiState.value = _movieDetailUiState.value.copy(
                    reviewsUiState = ReviewsUiState(reviews = reviews)
                )
            }.onFailure { error ->
                error.printStackTrace()
                _movieDetailUiState.value = _movieDetailUiState.value.copy(
                    reviewsUiState = ReviewsUiState(loadingState = Error(error))
                )
            }
        }
    }
}
