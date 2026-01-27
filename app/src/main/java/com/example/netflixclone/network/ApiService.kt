package com.example.netflixclone.network



import com.example.netflixclone.models.MediaResponse
import com.example.netflixclone.models.Movie
import com.example.netflixclone.models.Tv
import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiService {

    @GET("movie/popular")
    fun getPopularMovies(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int
    ): Call<MediaResponse<Movie>>

    @GET("tv/popular")
    fun getPopularTv(
        @Query("api_key") apiKey: String,
        @Query("page") page: Int
    ): Call<MediaResponse<Tv>>
    @GET("search/multi")
    fun searchMulti(
        @Query("api_key") apiKey: String,
        @Query("query") query: String,
        @Query("page") page: Int = 1
    ): Call<MediaResponse<Map<String, Any>>> // we'll parse manually in search

    @GET("search/movie")
    fun searchMovies(
        @Query("api_key") apiKey: String,
        @Query("query") query: String
    ): Call<MediaResponse<Movie>>


}