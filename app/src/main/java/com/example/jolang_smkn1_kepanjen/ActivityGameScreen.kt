package com.example.jolang_smkn1_kepanjen

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.jolang_smkn1_kepanjen.databinding.ActivityGameScreenBinding
import org.json.JSONArray
import java.net.URL
import kotlin.concurrent.thread

class ActivityGameScreen : AppCompatActivity() {
    private lateinit var binding: ActivityGameScreenBinding
    private var wordsArray: JSONArray = JSONArray()
    private var currentIndex = 0
    private var totalScore = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGameScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val gameId = intent.getIntExtra("GAME_ID", 1)


        binding.btnNext.setOnClickListener {
            checkAnswer()
            if (currentIndex < wordsArray.length() - 1) {
                currentIndex++
                showWord()
            } else {
                Toast.makeText(this, "Game Selesai! Poin: $totalScore", Toast.LENGTH_LONG).show()
                finish()
            }
        }


        binding.btnprev.setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                showWord()
            }
        }


        thread {
            try {
                val jsonString = URL("http://10.0.2.2:5000/api/words/$gameId").readText()
                wordsArray = JSONArray(jsonString)

                runOnUiThread {
                    if (wordsArray.length() > 0) {
                        currentIndex = 0
                        showWord()
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    Toast.makeText(this, "Koneksi Gagal: ${e.message}", Toast.LENGTH_LONG).show()
                }
            }
        }
    }

    private fun showWord() {
        if (wordsArray.length() == 0) return
        val currentObj = wordsArray.getJSONObject(currentIndex)
        val word = currentObj.getString("word")


        binding.txtFruit.text = scramble(word)


        val et = binding.inputguess.editText
        et?.setText("")

        binding.btnprev.isEnabled = (currentIndex > 0)
        if (currentIndex == wordsArray.length() - 1) {
            binding.btnNext.text = "Finish"
        } else {
            binding.btnNext.text = "Next"
        }
    }

    private fun checkAnswer() {
        if (wordsArray.length() == 0) return
        val currentObj = wordsArray.getJSONObject(currentIndex)
        val targetWord = currentObj.getString("word")
        val point = currentObj.getInt("point")

        val userGuess = binding.inputguess.editText?.text?.toString()?.trim() ?: ""
        if (userGuess.equals(targetWord, ignoreCase = true)) {
            totalScore += point
        }
    }

    private fun scramble(word: String): String {
        if (word.length <= 1) return word
        var result: String
        var count = 0
        do {
            result = word.toCharArray().toList().shuffled().joinToString("")
            count++
        } while (result.equals(word, ignoreCase = true) && count < 10)
        return result
    }
}