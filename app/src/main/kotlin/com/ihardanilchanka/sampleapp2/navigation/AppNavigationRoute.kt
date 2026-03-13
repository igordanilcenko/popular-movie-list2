package com.ihardanilchanka.sampleapp2.navigation

object AppNavigationRoute {
    const val popularMovieList = "popular-movies"

    const val movieDetailIdArg = "movieId"
    const val movieDetail = "movie/{$movieDetailIdArg}"

    fun movieDetail(movieId: Int): String = "movie/$movieId"
}
