//kotlin - bingo app - home page
package com.example.netflixclone

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.netflixclone.adapters.PosterAdapter
import com.example.netflixclone.models.Movie
import com.example.netflixclone.models.Tv
import com.example.netflixclone.models.MediaResponse
import com.example.netflixclone.network.RetrofitClient

// ✅ Correct Retrofit imports
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class HomeActivity : AppCompatActivity() {

    private lateinit var rvMovies: RecyclerView
    private lateinit var rvTv: RecyclerView
    private lateinit var btnSeeAllMovies: Button
    private lateinit var btnSeeAllTv: Button
    private lateinit var btnSearch: ImageButton

    private val apiKey = "your_api_key"

    private var moviePage = 1
    private var tvPage = 1
    private val movieList = mutableListOf<Movie>()
    private val tvList = mutableListOf<Tv>()

    private lateinit var movieAdapter: PosterAdapter
    private lateinit var tvAdapter: PosterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        rvMovies = findViewById(R.id.rvMovies)
        rvTv = findViewById(R.id.rvTv)
        btnSeeAllMovies = findViewById(R.id.btnSeeAllMovies)
        btnSeeAllTv = findViewById(R.id.btnSeeAllTv)
        btnSearch = findViewById(R.id.btnSearch)

        movieAdapter = PosterAdapter(this, movieList, null)
        tvAdapter = PosterAdapter(this, null, tvList)

        rvMovies.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvMovies.adapter = movieAdapter

        rvTv.layoutManager = LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        rvTv.adapter = tvAdapter

        rvMovies.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                if (!rv.canScrollHorizontally(1)) {
                    moviePage++
                    loadMovies()
                }
            }
        })

        rvTv.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(rv: RecyclerView, dx: Int, dy: Int) {
                if (!rv.canScrollHorizontally(1)) {
                    tvPage++
                    loadTvs()
                }
            }
        })

        btnSeeAllMovies.setOnClickListener {
            val intent = Intent(this, AllActivity::class.java)
            intent.putExtra("type", "movies")
            startActivity(intent)

        }

        btnSeeAllTv.setOnClickListener {
            val intent = Intent(this, AllActivity::class.java)
            intent.putExtra("type", "tv")
            startActivity(intent)

        }

        btnSearch.setOnClickListener {
            startActivity(Intent(this, SearchActivity::class.java))
        }

        loadMovies()
        loadTvs()
    }
    private fun loadMovies() {
        RetrofitClient.api.getPopularMovies(apiKey, moviePage)
            .enqueue(object : Callback<MediaResponse<Movie>> {

                override fun onResponse(
                    call: Call<MediaResponse<Movie>>,
                    response: Response<MediaResponse<Movie>>
                ) {
                    response.body()?.results?.let {
                        movieList.addAll(it)
                        movieAdapter.notifyDataSetChanged()
                    }
                }

                override fun onFailure(call: Call<MediaResponse<Movie>>, t: Throwable) {
                    t.printStackTrace()
                }
            })
    }

    private fun loadTvs() {
        RetrofitClient.api.getPopularTv(apiKey, tvPage)
            .enqueue(object : Callback<MediaResponse<Tv>> {

                override fun onResponse(
                    call: Call<MediaResponse<Tv>>,
                    response: Response<MediaResponse<Tv>>
                ) {
                    response.body()?.results?.let {
                        tvList.addAll(it)
                        tvAdapter.notifyDataSetChanged()
                    }
                }
                override fun onFailure(call: Call<MediaResponse<Tv>>, t: Throwable) {
                    t.printStackTrace()
                }
                })
        }
}
