
package com.example.netflixclone

import android.os.Bundle
import android.view.inputmethod.EditorInfo
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.netflixclone.adapters.PosterAdapter
import com.example.netflixclone.models.Movie
import com.example.netflixclone.models.MediaResponse
import com.example.netflixclone.network.RetrofitClient
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class SearchActivity : AppCompatActivity() {

    private lateinit var etSearch: EditText
    private lateinit var rvSearch: RecyclerView

    private val apiKey = "25246bcc0a719bf13b577e6665bacdbb"
    private val movieList = mutableListOf<Movie>()
    private lateinit var adapter: PosterAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_search)
        etSearch = findViewById(R.id.etSearch)
        rvSearch = findViewById(R.id.rvSearch)

        rvSearch.layoutManager = GridLayoutManager(this, 3)
        adapter = PosterAdapter(this, movieList, null)
        rvSearch.adapter = adapter

        etSearch.setOnEditorActionListener { v, actionId, _ ->
            if (actionId == EditorInfo.IME_ACTION_SEARCH) {
                val q = v.text.toString().trim()
                if (q.isNotEmpty()) searchMovies(q)
                true
            } else false
        }
    }

    private fun searchMovies(query: String) {
        movieList.clear()
        adapter.notifyDataSetChanged()

        RetrofitClient.api.searchMovies(apiKey, query)
            .enqueue(object : Callback<MediaResponse<Movie>> {
                override fun onResponse(
                    call: Call<MediaResponse<Movie>>,
                    response: Response<MediaResponse<Movie>>
                ) {
                    val result = response.body()?.results
                    if (result != null) {
                        movieList.addAll(result)
                        adapter.notifyDataSetChanged()
                    }
                }

                override fun onFailure(call: Call<MediaResponse<Movie>>, t: Throwable) {
                    t.printStackTrace()
                }
                })
        }
}
