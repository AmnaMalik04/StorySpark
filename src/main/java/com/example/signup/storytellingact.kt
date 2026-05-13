package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class storytellingact : AppCompatActivity() {

    private lateinit var btnTextAudio: Button
    private lateinit var btnSign: Button
    private lateinit var btnMainMenu: Button  // Main Menu button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.storytelling) // your XML file

        // Find buttons by ID
        btnTextAudio = findViewById(R.id.btnTextAudio)
        btnSign = findViewById(R.id.btnSign)
        btnMainMenu = findViewById(R.id.btnMainMenu)  // initialize Main Menu button

        // Open Text + Audio activity
        btnTextAudio.setOnClickListener {
            val intent = Intent(this, textaudioactivity::class.java)
            startActivity(intent)
        }

        // Open Sign Language activity
        btnSign.setOnClickListener {
            val intent = Intent(this, signactivity::class.java)
            startActivity(intent)
        }


        btnMainMenu.setOnClickListener {
            val intent = Intent(this, speech::class.java)
            startActivity(intent)
        }
    }
}
