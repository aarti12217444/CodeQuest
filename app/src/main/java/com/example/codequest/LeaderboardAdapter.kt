package com.example.codequest

import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.cardview.widget.CardView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class LeaderboardAdapter(
    private val list: List<LeaderboardModel>,
    private val currentUserId: String
) : RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

    class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvRank: TextView = view.findViewById(R.id.tvRank)
        val tvName: TextView = view.findViewById(R.id.tvName)
        val tvScore: TextView = view.findViewById(R.id.tvScore)
        val imgProfile: ImageView = view.findViewById(R.id.imgProfile)
        val cardRoot: CardView = view.findViewById(R.id.cardRoot)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.leaderboard_item, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount(): Int = list.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {

        val item = list[position]
        val rank = position + 1

        // Rank
        holder.tvRank.text = if (rank == 1) "👑" else "$rank"

        holder.tvName.text = item.username
        holder.tvScore.text = "Score: ${item.score}"

        // 🔥 Top 3 Highlight
        when (rank) {
            1 -> holder.cardRoot.setCardBackgroundColor(Color.parseColor("#FFF3CD"))
            2 -> holder.cardRoot.setCardBackgroundColor(Color.parseColor("#E3F2FD"))
            3 -> holder.cardRoot.setCardBackgroundColor(Color.parseColor("#E8F5E9"))
            else -> holder.cardRoot.setCardBackgroundColor(Color.WHITE)
        }

        // 🔥 Current User Highlight (Override color)
        if (item.userId == currentUserId) {
            holder.cardRoot.setCardBackgroundColor(Color.parseColor("#FFE082"))
        }

        // 🔥 Profile Image (Make sure profileUrl exists in model)
        Glide.with(holder.itemView.context)
            .load(item.profileUrl)
            .placeholder(R.drawable.profile_placeholder)
            .into(holder.imgProfile)

        // 🔥 Smooth Animation
        holder.itemView.translationY = 80f
        holder.itemView.alpha = 0f
        holder.itemView.animate()
            .translationY(0f)
            .alpha(1f)
            .setDuration(300)
            .start()
    }
}