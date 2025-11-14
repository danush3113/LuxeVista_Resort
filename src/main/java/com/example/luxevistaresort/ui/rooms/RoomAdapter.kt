package com.example.luxevistaresort.ui.rooms

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.luxevistaresort.data.rooms.RoomEntity
import com.example.luxevistaresort.databinding.ItemRoomBinding

class RoomAdapter(private val rooms: List<RoomEntity>) : RecyclerView.Adapter<RoomAdapter.RoomViewHolder>() {

    inner class RoomViewHolder(val binding: ItemRoomBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RoomViewHolder {
        val binding = ItemRoomBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return RoomViewHolder(binding)
    }

    override fun onBindViewHolder(holder: RoomViewHolder, position: Int) {
        val room = rooms[position]
        holder.binding.apply {
            textTitle.text = room.title
            textDesc.text = room.description
            textPrice.text = "$ ${room.pricePerNight}"
            imageView.setImageResource(room.imageResId)
        }
    }

    override fun getItemCount(): Int = rooms.size
}
