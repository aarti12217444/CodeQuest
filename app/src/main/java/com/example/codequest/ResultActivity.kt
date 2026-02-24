package com.example.codequest

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class ResultActivity : AppCompatActivity() {

    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val root = findViewById<LinearLayout>(R.id.resultRoot)
        root.alpha = 0f
        root.animate().alpha(1f).setDuration(800).start()

        val streakText = findViewById<TextView>(R.id.tvResultStreak)
        val badgeMsg = findViewById<TextView>(R.id.tvBadgeMsg)
        val btn = findViewById<Button>(R.id.btnBackDashboard)

        val score = intent.getIntExtra("score", 0)

        // Show Score
        streakText.text = "Your Score: $score / 5"

        when {
            score == 5 -> badgeMsg.text = "🏆 PERFECT SCORE!"
            score >= 3 -> badgeMsg.text = "🔥 Great Job!"
            else -> badgeMsg.text = "Keep Practicing!"
        }

        // ✅ Save score to leaderboard
        saveScore(score)

        btn.setOnClickListener {
            startActivity(Intent(this, DashboardActivity::class.java))
            finish()
        }
    }

    private fun saveScore(score: Int) {

        val user = auth.currentUser ?: return
        val userId = user.uid
        val username = user.email ?: "Player"

        val data = hashMapOf(
            "userId" to userId,
            "username" to username,
            "score" to score,
            "timestamp" to System.currentTimeMillis()
        )

        db.collection("leaderboard")
            .add(data)
    }
}