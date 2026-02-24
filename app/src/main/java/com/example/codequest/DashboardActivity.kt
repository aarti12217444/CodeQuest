package com.example.codequest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class DashboardActivity : AppCompatActivity() {

    private lateinit var streakText: TextView
    private lateinit var startBtn: Button
    private lateinit var leaderboardBtn: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        streakText = findViewById(R.id.tvStreak)
        startBtn = findViewById(R.id.btnStartGame)
        leaderboardBtn = findViewById(R.id.btnLeaderboard)

        val bronze = findViewById<ImageView>(R.id.bronzeBadge)
        val silver = findViewById<ImageView>(R.id.silverBadge)
        val gold = findViewById<ImageView>(R.id.goldBadge)

        // Temporary streak value (replace later with real data)
        val streak = 0

        streakText.text = "🔥 Streak: $streak Days"

        if (streak >= 3) bronze.setImageResource(android.R.drawable.star_big_on)
        if (streak >= 7) silver.setImageResource(android.R.drawable.star_big_on)
        if (streak >= 30) gold.setImageResource(android.R.drawable.star_big_on)

        startBtn.setOnClickListener {
            startActivity(Intent(this, GameActivity::class.java))
        }

        leaderboardBtn.setOnClickListener {
            startActivity(Intent(this, LeaderboardActivity::class.java))
        }
    }
}