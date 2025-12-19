package com.example.tugas_week_6

import android.content.Context
import android.widget.ImageView
import com.bumptech.glide.Glide

class GlideImageLoader(private val context: Context) : ImageLoader {
    override fun load(imageUrl: String, target: ImageView) {
        Glide.with(context)
            .load(imageUrl)
            .centerCrop()
            .into(target)
    }
}
