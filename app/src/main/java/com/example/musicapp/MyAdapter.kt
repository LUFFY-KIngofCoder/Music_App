package com.example.musicapp

import android.app.Activity
import android.media.MediaPlayer
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import androidx.constraintlayout.widget.ConstraintSet
import androidx.core.net.toUri
import androidx.recyclerview.widget.RecyclerView
import com.squareup.picasso.Picasso

class MyAdapter(val context: Activity, var datalist: List<Data>) : RecyclerView.Adapter<MyAdapter.MyViewHolder>() {

    class MyViewHolder(itemView: View): RecyclerView.ViewHolder(itemView) {

        val image: ImageView
        val title: TextView
        val play: ImageButton
        val pause: ImageButton

        init{
            image = itemView.findViewById(R.id.dp)
            title = itemView.findViewById(R.id.song)
            play = itemView.findViewById(R.id.play)
            pause = itemView.findViewById(R.id.pause)
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
        // what to show if failed to load data
        val itemView = LayoutInflater.from(context).inflate(R.layout.each_item, parent, false)
        return MyViewHolder(itemView)
    }

    override fun getItemCount(): Int {
        return datalist.size
    }

    override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
        // add datat to the view

        val currentData = datalist[position]
        val mediaplayer = MediaPlayer.create(context, currentData.preview.toUri())

        holder.title.text = currentData.title
        Picasso.get().load(currentData.album.cover).into(holder.image)

        holder.play.setOnClickListener {
            mediaplayer.start()
        }
        holder.pause.setOnClickListener {
            mediaplayer.pause()
        }

    }

    fun UpdateData(newData: List<Data>){
        datalist = newData
        notifyDataSetChanged()
    }

}
