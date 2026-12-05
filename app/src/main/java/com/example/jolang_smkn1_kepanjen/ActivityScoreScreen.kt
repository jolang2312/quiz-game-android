package com.example.jolang_smkn1_kepanjen

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

class ActivityScoreScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_score_screen)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        val rvLeaderboard = findViewById<RecyclerView>(R.id.rvLeaderboard)
        rvLeaderboard.layoutManager = LinearLayoutManager(this)

        val dummyLeaderboard = JSONArray("""
            [
                {"name": "Budi", "score": 95},
                {"name": "Siti", "score": 88},
                {"name": "Agus", "score": 75}
            ]
        """.trimIndent())

        rvLeaderboard.adapter = LeaderboardAdapter(dummyLeaderboard)
    }

    class LeaderboardAdapter(private val list: JSONArray) :
        RecyclerView.Adapter<LeaderboardAdapter.ViewHolder>() {

        class ViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
            val txtInfo: TextView = view.findViewById(android.R.id.text1)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context)
                .inflate(android.R.layout.simple_list_item_1, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = list.getJSONObject(position)
            val name = item.optString("name", "Player")
            val score = item.optInt("score", 0)
            holder.txtInfo.text = "${position + 1}. $name - Score: $score"
        }

        override fun getItemCount(): Int = list.length()
    }
}