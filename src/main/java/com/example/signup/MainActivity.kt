package com.example.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var selectedCard: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val devCard = findViewById<LinearLayout>(R.id.devCard)
        val supportCard = findViewById<LinearLayout>(R.id.supportCard)
        val signCard = findViewById<LinearLayout>(R.id.signCard)
        val createBtn = findViewById<Button>(R.id.createBtn)

        // EditTexts
        val childNameEdit = findViewById<EditText>(R.id.childName)
        val parentNameEdit = findViewById<EditText>(R.id.parentName)
        val emailEdit = findViewById<EditText>(R.id.email)
        val passwordEdit = findViewById<EditText>(R.id.password)

        // Card selection
        devCard.setOnClickListener { selectedCard = "speech" }
        supportCard.setOnClickListener { selectedCard = "support" }
        signCard.setOnClickListener { selectedCard = "sign" }

        createBtn.setOnClickListener {
            if (selectedCard == null) {
                Toast.makeText(this, "Please select a learning path", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Get values from EditTexts
            val childName = childNameEdit.text.toString().trim()
            val parentName = parentNameEdit.text.toString().trim()
            val email = emailEdit.text.toString().trim()
            val password = passwordEdit.text.toString().trim()

            // Basic validation
            if (childName.isEmpty() || parentName.isEmpty() || email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Email validation
            if (!email.contains("@")) {
                Toast.makeText(this, "Please enter a valid email", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Password validation
            if (password.length < 6) {
                Toast.makeText(this, "Password must be at least 6 characters", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Pass data to speech activity if selected
            if (selectedCard == "sign") {
                val intent = Intent(this, speech::class.java)
                intent.putExtra("childName", childName)
                intent.putExtra("parentName", parentName)
                intent.putExtra("email", email)
                intent.putExtra("password", password)
                startActivity(intent)
            }
        }
    }
}
