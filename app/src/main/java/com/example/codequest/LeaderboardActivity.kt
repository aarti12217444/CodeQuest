package com.example.codequest

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

class LeaderboardActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_leaderboard)

        recyclerView = findViewById(R.id.recyclerLeaderboard)
        recyclerView.layoutManager = LinearLayoutManager(this)
        val swipeRefresh = findViewById<SwipeRefreshLayout>(R.id.swipeRefresh)

        swipeRefresh.setOnRefreshListener {
            loadLeaderboard()
            swipeRefresh.isRefreshing = false
        }

        loadLeaderboard()
    }

    private fun loadLeaderboard() {

        val currentUserId =
            com.google.firebase.auth.FirebaseAuth.getInstance().currentUser?.uid ?: ""

        db.collection("leaderboard")
            .orderBy("score", Query.Direction.DESCENDING)
            .limit(10)
            .get()
            .addOnSuccessListener { result ->

                val list = mutableListOf<LeaderboardModel>()

                for (doc in result) {

                    val name = doc.getString("username") ?: "Player"
                    val score = (doc.getLong("score") ?: 0).toInt()
                    val userId = doc.getString("userId") ?: ""
                    val profileUrl = doc.getString("profileUrl") ?: ""

                    list.add(
                        LeaderboardModel(
                            userId = userId,
                            username = name,
                            score = score,
                            profileUrl = profileUrl
                        )
                    )
                }

                recyclerView.adapter = LeaderboardAdapter(list, currentUserId)
            }
    }
}