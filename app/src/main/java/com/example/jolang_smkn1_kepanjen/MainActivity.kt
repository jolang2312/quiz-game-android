package com.example.jolang_smkn1_kepanjen

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.jolang_smkn1_kepanjen.databinding.ActivityMainBinding
import org.json.JSONArray
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import kotlin.concurrent.thread

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        binding.rvDetailGame.layoutManager = LinearLayoutManager(this)

        loadGameData()
    }

    private fun loadGameData() {
        thread {
            try {

                val connection = (URL("http://10.0.2.2:5000/api/games").openConnection() as HttpURLConnection).apply {
                    connectTimeout = 3000
                    readTimeout = 3000
                }
                val jsonString = connection.inputStream.bufferedReader().use { it.readText() }
                val jsonArray = parseJsonArray(jsonString)

                runOnUiThread {
                    setGameAdapter(jsonArray)
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(
                        this,
                        "Server offline/tidak terjangkau: ${e.message}\nMenampilkan data sampel.",
                        Toast.LENGTH_SHORT
                    ).show()

                    val dummyGames = JSONArray("""
                        [
                            {"id": 1, "name": "EduSpark Word Guess", "category": "Fruit", "totalPlayer": 6},
                            {"id": 2, "name": "Tebak Kata Hewan", "category": "Animal", "totalPlayer": 10},
                            {"id": 3, "name": "Kuis Matematika", "category": "Math", "totalPlayer": 4}
                        ]
                    """.trimIndent())
                    setGameAdapter(dummyGames)
                }
            }
        }
    }

    private fun parseJsonArray(jsonString: String): JSONArray {
        val trimmed = jsonString.trim()
        return if (trimmed.startsWith("[")) {
            JSONArray(trimmed)
        } else {
            val jsonObject = JSONObject(trimmed)
            when {
                jsonObject.has("data") -> jsonObject.getJSONArray("data")
                jsonObject.has("games") -> jsonObject.getJSONArray("games")
                else -> JSONArray()
            }
        }
    }

    private fun setGameAdapter(gamesArray: JSONArray) {
        binding.rvDetailGame.adapter = GameAdapter(gamesArray) { gameId ->
            val intent = Intent(this@MainActivity, ActivityGameScreen::class.java).apply {
                putExtra("GAME_ID", gameId)
            }
            startActivity(intent)
        }
    }

    class GameAdapter(
        private val games: JSONArray,
        private val onClick: (Int) -> Unit
    ) : RecyclerView.Adapter<GameAdapter.ViewHolder>() {

        class ViewHolder(val view: View) : RecyclerView.ViewHolder(view) {
            val nameGame: TextView = view.findViewById(R.id.name_game)
            val categoryGame: TextView? = view.findViewById(R.id.txtdetailgame)
            val playersGame: TextView = view.findViewById(R.id.players)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
            val view = LayoutInflater.from(parent.context).inflate(R.layout.card_game_detail, parent, false)
            return ViewHolder(view)
        }

        override fun onBindViewHolder(holder: ViewHolder, position: Int) {
            val item = games.getJSONObject(position)
            val id = item.optInt("id", -1)
            val name = item.optString("name", "Unknown Game")
            val category = item.optString("category", "")
            val totalPlayer = item.optInt("totalPlayer", item.optInt("total_player", 0))

            holder.nameGame.text = name
            holder.categoryGame?.text = category
            holder.playersGame.text = "$totalPlayer player"

            holder.view.setOnClickListener {
                if (id != -1) {
                    onClick(id)
                }
            }
        }

        override fun getItemCount(): Int = games.length()
    }
}