package com.example.netflixclone.models

import java.io.Serializable

data class Movie(
    val id: Int,
    val title: String?,
    val overview: String?,
    val poster_path: String?,
    val vote_average: Float?
):Serializable