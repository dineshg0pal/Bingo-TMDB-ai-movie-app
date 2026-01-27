package com.example.netflixclone.models

import java.io.Serializable

data class Tv(
    val id: Int,
    val name: String?,
    val overview: String?,
    val poster_path: String?,
    val vote_average: Float?
):Serializable