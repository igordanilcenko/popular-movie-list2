package com.ihardanilchanka.sampleapp2.data.model

import com.ihardanilchanka.sampleapp2.domain.model.RawMovie
import com.squareup.moshi.Json
import java.util.Date

data class MovieDetailDto(
    @param:Json(name = "id") val id: Int,
    @param:Json(name = "poster_path") val posterPath: String?,
    @param:Json(name = "overview") val overview: String,
    @param:Json(name = "release_date") val releaseDate: Date?,
    @param:Json(name = "title") val title: String,
    @param:Json(name = "backdrop_path") val backdropPath: String?,
    @param:Json(name = "vote_average") val voteAverage: Double,
    @param:Json(name = "genres") val genres: List<GenreDto>,
) {
    fun toRawMovie() = RawMovie(
        id = id,
        title = title,
        overview = overview,
        releaseDate = releaseDate,
        voteAverage = voteAverage,
        genreIds = genres.map { it.id },
        posterPath = posterPath,
        backdropPath = backdropPath,
    )
}
