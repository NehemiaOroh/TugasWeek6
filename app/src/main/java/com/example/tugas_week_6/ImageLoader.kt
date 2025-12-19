package com.example.tugas_week_6

import android.widget.ImageView

interface ImageLoader {
    fun load(imageUrl: String, target: ImageView)
}
