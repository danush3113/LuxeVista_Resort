package com.example.luxevistaresort.ui.services

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.luxevistaresort.data.service.ServiceEntity
import com.example.luxevistaresort.databinding.ItemServiceBinding

class ServiceAdapter(private val services: List<ServiceEntity>) : RecyclerView.Adapter<ServiceAdapter.ServiceViewHolder>() {

    inner class ServiceViewHolder(val binding: ItemServiceBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ServiceViewHolder {
        val binding = ItemServiceBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ServiceViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ServiceViewHolder, position: Int) {
        val service = services[position]
        holder.binding.apply {
            textTitle.text = service.name
            textDesc.text = service.description
            textPrice.text = "$ ${service.price}"
            imageView.setImageResource(service.imageResId)
        }
    }

    override fun getItemCount(): Int = services.size
}
