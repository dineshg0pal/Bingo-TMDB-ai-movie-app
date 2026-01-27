package com.example.netflixclone.models

data class MediaResponse<T>(
    val page: Int,
    val results: List<T>,
    val total_pages:Int
)