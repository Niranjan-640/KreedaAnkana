package com.example.kreedaankana.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.kreedaankana.databinding.ItemScoreBinding

class ScoreWallAdapter(private var scores: List<String>) :
    RecyclerView.Adapter<ScoreWallAdapter.ViewHolder>() {

    class ViewHolder(val binding: ItemScoreBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemScoreBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val rawData = scores[position]
        // Data format: "TeamA score TeamB"
        val parts = rawData.split(" ")
        if (parts.size >= 3) {
            holder.binding.tvTeamA.text = parts[0]
            holder.binding.tvScoreDisplay.text = parts[1]
            holder.binding.tvTeamB.text = parts[2]
        } else {
            holder.binding.tvTeamA.text = rawData
            holder.binding.tvScoreDisplay.text = "VS"
            holder.binding.tvTeamB.text = ""
        }
    }

    override fun getItemCount() = scores.size

    fun updateList(newList: List<String>) {
        scores = newList
        notifyDataSetChanged()
    }
}
