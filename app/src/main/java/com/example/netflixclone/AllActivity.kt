package com.example.netflixclone

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.netflixclone.adapters.PosterAdapter
import com.example.netflixclone.models.MediaResponse
import com.example.netflixclone.models.Movie
import com.example.netflixclone.models.Tv
import com.example.netflixclone.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class AllActivity : AppCompatActivity() {

    private lateinit var rvAll: RecyclerView
    private lateinit var tvAllTitle: TextView

    private val apiKey = "25246bcc0a719bf13b577e6665bacdbb"

    private var movieList = mutableListOf<Movie>()
    private var tvList = mutableListOf<Tv>()

    private lateinit var movieAdapter: PosterAdapter
    private lateinit var tvAdapter: PosterAdapter

    private var currentPage = 1
    private var isLoading = false
    private var type = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_all)

        rvAll = findViewById(R.id.rvAll)
        tvAllTitle = findViewById(R.id.tvAllTitle)

        type = intent.getStringExtra("type") ?: "movies"

        rvAll.layoutManager = GridLayoutManager(this, 3)

        if (type == "movies") {
            tvAllTitle.text = "All Movies"
            movieAdapter = PosterAdapter(this, movieList, null)
            rvAll.adapter = movieAdapter
            loadMovies()

        } else {
            tvAllTitle.text = "All TV Shows"
            tvAdapter = PosterAdapter(this, null, tvList)
            rvAll.adapter = tvAdapter
            loadTvShows()
        }

        rvAll.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {

                if (dy > 0) { // scrolling down only
                    val layoutManager = rvAll.layoutManager as GridLayoutManager
                    val totalItems = layoutManager.itemCount
                    val lastVisible = layoutManager.findLastVisibleItemPosition()

                    if (!isLoading && lastVisible + 6 >= totalItems) {
                        isLoading = true
                        currentPage++

                        if (type == "movies") loadMovies()
                        else loadTvShows()
                    }
                }
            }
        })
    }

    private fun loadMovies() {
        RetrofitClient.api.getPopularMovies(apiKey, currentPage)
            .enqueue(object : Callback<MediaResponse<Movie>> {
                override fun onResponse(
                    call: Call<MediaResponse<Movie>>,
                    response: Response<MediaResponse<Movie>>
                ) {
                    response.body()?.results?.let {
                        movieList.addAll(it)
                        movieAdapter.notifyDataSetChanged()
                    }
                    isLoading = false
                }

                override fun onFailure(call: Call<MediaResponse<Movie>>, t: Throwable) {
                    isLoading = false
                }
            })
    }

    private fun loadTvShows() {
        RetrofitClient.api.getPopularTv(apiKey, currentPage)
            .enqueue(object : Callback<MediaResponse<Tv>> {
                override fun onResponse(
                    call: Call<MediaResponse<Tv>>,
                    response: Response<MediaResponse<Tv>>
                ) {
                    response.body()?.results?.let {
                        tvList.addAll(it)
                        tvAdapter.notifyDataSetChanged()
                    }
                    isLoading = false
                }

                override fun onFailure(call: Call<MediaResponse<Tv>>, t: Throwable) {
                    isLoading = false
                }
            })
    }
}
