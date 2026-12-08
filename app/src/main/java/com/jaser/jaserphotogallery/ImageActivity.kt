package com.jaser.jaserphotogallery

import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class ImageActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_image)

        val imgLarge = findViewById<ImageView>(R.id.imgLarge)

        val imageId = intent.getIntExtra("IMAGE_ID", 0)

        if (imageId != 0) {
            imgLarge.setImageResource(imageId)
        }
    }
}