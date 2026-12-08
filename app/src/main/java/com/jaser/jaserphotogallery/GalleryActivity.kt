package com.jaser.jaserphotogallery
import android.content.Intent
import android.os.Bundle
import android.widget.GridView
import androidx.appcompat.app.AppCompatActivity

class GalleryActivity : AppCompatActivity() {

    private lateinit var imagesGrid: GridView
    private lateinit var imageList: List<ImageData>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gallery)

        imagesGrid = findViewById(R.id.imagesGrid)

        imageList = listOf(
            ImageData("Hobbies", R.drawable.img_hobby),
            ImageData("Pets", R.drawable.img_pet),
            ImageData("Favorite Games", R.drawable.img_game),
            ImageData("Cars", R.drawable.img_car),
            ImageData("Pokémon", R.drawable.img_pokemon),
            ImageData("Navy Photos", R.drawable.img_navy)
        )

        val adapter = ImageAdapter(this, imageList)
        imagesGrid.adapter = adapter
        imagesGrid.setOnItemClickListener { _, _, position, _ ->

            val intent = Intent(this, ImageActivity::class.java)

            intent.putExtra(
                "IMAGE_ID",
                imageList[position].imageId
            )

            startActivity(intent)
        }
    }
}