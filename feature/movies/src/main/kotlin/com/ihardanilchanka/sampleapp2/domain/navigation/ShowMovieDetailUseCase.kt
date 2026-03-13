package com.ihardanilchanka.sampleapp2.domain.navigation

import com.ihardanilchanka.sampleapp2.domain.usecase.UseCase

class ShowMovieDetailUseCase(
    private val navigationController: MoviesNavigation,
) : UseCase<Int, Unit> {
    override fun invoke(arg: Int) {
        navigationController.goToMovieDetail(arg)
    }
}
