package com.example.kreedaankana.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kreedaankana.databinding.ItemTextBinding

class SportItemAdapter(private var items: List<String>) :
    RecyclerView.Adapter<SportItemAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemTextBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemTextBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.binding.text1.text = items[position]
    }

    override fun getItemCount() = items.size

    fun updateList(newList: List<String>) {
        items = newList
        notifyDataSetChanged()
    }
}
