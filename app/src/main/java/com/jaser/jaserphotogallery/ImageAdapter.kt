package com.jaser.jaserphotogallery

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.ImageView
import android.widget.TextView

class ImageAdapter(
    private val context: Context,
    private val imageList: List<ImageData>
) : BaseAdapter() {

    override fun getCount(): Int {
        return imageList.size
    }

    override fun getItem(position: Int): Any {
        return imageList[position]
    }

    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun getView(
        position: Int,
        convertView: View?,
        parent: ViewGroup
    ): View {

        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.row_item, parent, false)

        val imageView = view.findViewById<ImageView>(R.id.imgThumb)
        val textView = view.findViewById<TextView>(R.id.txtCaption)

        imageView.setImageResource(imageList[position].imageId)
        textView.text = imageList[position].title

        return view
    }
}