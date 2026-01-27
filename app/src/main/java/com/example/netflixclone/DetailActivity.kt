package com.example.netflixclone

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.example.netflixclone.models.Movie
import com.example.netflixclone.models.Tv

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val ivPoster = findViewById<ImageView>(R.id.ivDetailPoster)
        val tvTitle = findViewById<TextView>(R.id.tvDetailTitle)
        val tvRating = findViewById<TextView>(R.id.tvDetailRating)
        val tvOverview = findViewById<TextView>(R.id.tvDetailOverview)

        val type = intent.getStringExtra("type")
        if (type == "movie") {
            val movie = intent.getSerializableExtra("movie") as? Movie
            movie?.let {
                tvTitle.text = it.title ?: "Unknown"
                tvRating.text = "⭐ ${it.vote_average ?: "N/A"}"
                tvOverview.text = it.overview ?: "No description"
                val url = if (it.poster_path.isNullOrEmpty()) {
                    "file:///mnt/data/n1.jpg"
                } else "https://image.tmdb.org/t/p/w500${it.poster_path}"
                Glide.with(this).load(url).centerCrop().into(ivPoster)
            }
        } else {
            val tv = intent.getSerializableExtra("tv") as? Tv
            tv?.let {
                tvTitle.text = it.name ?: "Unknown"
                tvRating.text = "⭐ ${it.vote_average ?: "N/A"}"
                tvOverview.text = it.overview ?: "No description"
                val url = if (it.poster_path.isNullOrEmpty()) {
                    "file:///mnt/data/n2.jpg"
                } else "https://image.tmdb.org/t/p/w500${it.poster_path}"
                Glide.with(this).load(url).centerCrop().into(ivPoster)
            }
            }
        }
}
