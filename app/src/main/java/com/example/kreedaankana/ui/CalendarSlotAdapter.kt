package com.example.kreedaankana.ui

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kreedaankana.databinding.ItemCalendarSlotBinding

class CalendarSlotAdapter(private var items: List<Pair<String, String?>>) :
    RecyclerView.Adapter<CalendarSlotAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemCalendarSlotBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemCalendarSlotBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val (time, bookedBy) = items[position]
        holder.binding.tvSlotTime.text = time
        
        if (bookedBy == null) {
            holder.binding.tvStatus.text = "AVAILABLE"
            holder.binding.tvStatus.setTextColor(Color.parseColor("#2E7D32")) // Green
            holder.binding.tvBookedBy.visibility = View.GONE
            holder.binding.container.setBackgroundColor(Color.parseColor("#F1F8E9"))
        } else {
            holder.binding.tvStatus.text = "BOOKED"
            holder.binding.tvStatus.setTextColor(Color.parseColor("#C62828")) // Red
            holder.binding.tvBookedBy.text = "By: $bookedBy"
            holder.binding.tvBookedBy.visibility = View.VISIBLE
            holder.binding.container.setBackgroundColor(Color.parseColor("#FFEBEE"))
        }
    }

    override fun getItemCount() = items.size

    fun updateList(newList: List<Pair<String, String?>>) {
        items = newList
        notifyDataSetChanged()
    }
}
