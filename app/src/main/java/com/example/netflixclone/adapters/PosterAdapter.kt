package com.example.netflixclone.adapters



import android.content.Context
import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.netflixclone.DetailActivity
import com.example.netflixclone.R
import com.example.netflixclone.models.Movie
import com.example.netflixclone.models.Tv

class PosterAdapter(
    private val context: Context,
    private val movies: List<Movie>?,
    private val tvs: List<Tv>?
) : RecyclerView.Adapter<PosterAdapter.VH>() {

    inner class VH(view: View) : RecyclerView.ViewHolder(view) {
        val ivPoster: ImageView = view.findViewById(R.id.ivPoster)
        val tvTitle: TextView = view.findViewById(R.id.tvPosterTitle)
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        val v = LayoutInflater.from(parent.context).inflate(R.layout.item_poster, parent, false)
        return VH(v)
    }

    override fun onBindViewHolder(holder: VH, position: Int) {
        // If movies list provided, use it; otherwise use tvs
        if (movies != null) {
            val m = movies[position]
            holder.tvTitle.text = m.title ?: "Unknown"
            val imageUrl = posterUrl(m.poster_path)
            Glide.with(context).load(imageUrl).centerCrop().into(holder.ivPoster)
            holder.itemView.setOnClickListener {
                val intent = Intent(context, DetailActivity::class.java)
                intent.putExtra("type", "movie")
                intent.putExtra("movie", m)
                context.startActivity(intent)
            }
        } else if (tvs != null) {
            val t = tvs[position]
            holder.tvTitle.text = t.name ?: "Unknown"
            val imageUrl = posterUrl(t.poster_path)
            Glide.with(context).load(imageUrl).centerCrop().into(holder.ivPoster)
            holder.itemView.setOnClickListener {
                val intent = Intent(context, DetailActivity::class.java)
                intent.putExtra("type", "tv")
                intent.putExtra("tv", t)
                context.startActivity(intent)
            }
        }
    }

    override fun getItemCount(): Int {
        return movies?.size ?: tvs?.size ?: 0
    }

    private fun posterUrl(path: String?): String {
        return if (path.isNullOrEmpty()) {
            // fallback to local sample images rotate by hash to get variety
            val samples = listOf(
                "file:///mnt/data/n1.jpg",
                "file:///mnt/data/n2.jpg",
                "file:///mnt/data/n3.jpg",
                "file:///mnt/data/n4.jpg"
            )
            samples[Math.abs(path?.hashCode() ?: 0) % samples.size]
        } else {
            "https://image.tmdb.org/t/p/w500$path"
            }
        }
}