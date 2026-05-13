package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class speechtosignactivity : AppCompatActivity() {

    private lateinit var inputLetter: EditText
    private lateinit var btnShowSign: Button
    private lateinit var signImageView: ImageView
    private lateinit var outputText: TextView
    private lateinit var btnMainMenu: Button

    private val handler = Handler(Looper.getMainLooper()) // For delay

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.speechtosign)

        inputLetter = findViewById(R.id.etInputWord)
        btnShowSign = findViewById(R.id.btnShowSign)
        signImageView = findViewById(R.id.signImageView)
        btnMainMenu = findViewById(R.id.btnMainMenu)

        btnShowSign.setOnClickListener {
            val text = inputLetter.text.toString().trim().lowercase()

            if (text.isEmpty()) {
                Toast.makeText(this,"Please enter",Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            // Animate letters one by one
            showWordAsSigns(text)
        }

        btnMainMenu.setOnClickListener {

            finish()
        }
    }

    private fun showWordAsSigns(word: String) {
      

        var index = 0

        fun showNextLetter() {
            if (index < word.length) {
                val letter = word[index]
                val resId = getSignImage(letter)
                signImageView.setImageResource(resId)
                index++

                // Delay 800ms before showing next letter
                handler.postDelayed({ showNextLetter() }, 800)
            }
        }

        showNextLetter()
    }

    private fun getSignImage(letter: Char): Int {
        return when (letter) {
            'a' -> R.drawable.sign_a
            'b' -> R.drawable.sign_b
            'c' -> R.drawable.sign_c
            'd' -> R.drawable.sign_d
            'e' -> R.drawable.sign_e
            'f' -> R.drawable.sign_f
            'g' -> R.drawable.sign_g
            'h' -> R.drawable.sign_h
            'i' -> R.drawable.sign_i
            'j' -> R.drawable.sign_j
            'k' -> R.drawable.sign_k
            'l' -> R.drawable.sign_l
            'm' -> R.drawable.sign_m
            'n' -> R.drawable.sign_n
            'o' -> R.drawable.sign_o
            'p' -> R.drawable.sign_p
            'q' -> R.drawable.sign_q
            'r' -> R.drawable.sign_r
            's' -> R.drawable.sign_s
            't' -> R.drawable.sign_t
            'u' -> R.drawable.sign_u
            'v' -> R.drawable.sign_v
            'w' -> R.drawable.sign_w
            'x' -> R.drawable.sign_x
            'y' -> R.drawable.sign_y
            'z' -> R.drawable.sign_z
            else -> R.drawable.blank
        }
    }
}
