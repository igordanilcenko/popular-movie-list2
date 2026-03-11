package com.ihardanilchanka.sampleapp2.domain.navigation

interface MoviesNavigation {
    fun goBack()
    fun goToMovieDetail(movieId: Int)
}
