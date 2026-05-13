package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class signtospeechactivity : AppCompatActivity() {

    private lateinit var outputText: TextView
    private lateinit var btnMainMenu: Button
    private lateinit var btnDone: Button
    private val selectedLetters = StringBuilder()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.signtospeech)

        outputText = findViewById(R.id.outputText)
        btnMainMenu = findViewById(R.id.btnMainMenu)
        btnDone = findViewById(R.id.btnDone) // Make sure this matches XML

        // Letters A–Z + space
        val letters = arrayOf(
            "a","b","c","d","e","f","g","h","i",
            "j","k","l","m","n","o","p","q","r",
            "s","t","u","v","w","x","y","z","space"
        )

        // Assign click listener to each letter
        for (letter in letters) {
            val resId = if (letter == "space") R.id.space else resources.getIdentifier("sign_$letter", "id", packageName)
            val imageView = findViewById<ImageView>(resId)
            imageView?.setOnClickListener {
                if (letter == "space") {
                    selectedLetters.append("   ")
                } else {
                    selectedLetters.append(letter)
                }
                val displayText = selectedLetters.toString().uppercase()
                outputText.text = "Selected: $displayText"
            }
        }


        // Done button clears selection and shows final output
        btnDone.setOnClickListener {
            val textToShow = selectedLetters.toString().uppercase()
            if (textToShow.isNotEmpty()) {
                outputText.text = "Output: $textToShow"
                selectedLetters.clear()
            } else {
                Toast.makeText(this, "Select at least one letter!", Toast.LENGTH_SHORT).show()
            }
        }

        // Main Menu button
        btnMainMenu.setOnClickListener {

            finish()
        }
    }
}

