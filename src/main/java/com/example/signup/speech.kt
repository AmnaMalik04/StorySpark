package com.example.signup

import android.app.Activity
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.provider.MediaStore
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat

class speech : AppCompatActivity() {

    private lateinit var sidebar: LinearLayout
    private var isSidebarVisible = false
    private lateinit var profilePic: ImageView

    private val PICK_IMAGE = 100
    private val CAMERA_REQUEST = 101
    private val GALLERY_PERMISSION_CODE = 201
    private val CAMERA_PERMISSION_CODE = 202

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.speech)

        // Receive data
        val childName = intent.getStringExtra("childName") ?: "Child"
        val parentName = intent.getStringExtra("parentName") ?: "Parent"
        val email = intent.getStringExtra("email") ?: "email@example.com"

        val txtGreeting = findViewById<TextView>(R.id.txtGreeting)
        txtGreeting.text = "Hello, $childName"

        sidebar = findViewById(R.id.sidebar)
        profilePic = findViewById(R.id.profilePic)

        findViewById<TextView>(R.id.txtChildName).text = childName
        findViewById<TextView>(R.id.txtParentName).text = parentName
        findViewById<TextView>(R.id.txtEmail).text = email

        val btnMenu = findViewById<TextView>(R.id.btnMenu)
        val btnChangeProfile = findViewById<LinearLayout>(R.id.btnChangeProfile)

        btnMenu.setOnClickListener {
            sidebar.visibility = if (isSidebarVisible) LinearLayout.GONE else LinearLayout.VISIBLE
            isSidebarVisible = !isSidebarVisible
        }

        btnChangeProfile.setOnClickListener {
            val options = arrayOf("Choose from Gallery", "Take Photo")
            AlertDialog.Builder(this)
                .setTitle("Change Profile Picture")
                .setItems(options) { _, which ->
                    if (which == 0) checkGalleryPermission()
                    else checkCameraPermission()
                }
                .show()
        }

        findViewById<LinearLayout>(R.id.cardSignToSpeech)
            .setOnClickListener { startActivity(Intent(this, signtospeechactivity::class.java)) }

        findViewById<LinearLayout>(R.id.cardSpeechToSign)
            .setOnClickListener { startActivity(Intent(this, speechtosignactivity::class.java)) }

        findViewById<LinearLayout>(R.id.cardStorytelling)
            .setOnClickListener { startActivity(Intent(this, storytellingact::class.java)) }
    }

    /* ---------------- PERMISSIONS ---------------- */

    private fun checkGalleryPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.READ_MEDIA_IMAGES
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(android.Manifest.permission.READ_MEDIA_IMAGES),
                    GALLERY_PERMISSION_CODE
                )
            } else openGallery()
        } else {
            if (ContextCompat.checkSelfPermission(
                    this,
                    android.Manifest.permission.READ_EXTERNAL_STORAGE
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                ActivityCompat.requestPermissions(
                    this,
                    arrayOf(android.Manifest.permission.READ_EXTERNAL_STORAGE),
                    GALLERY_PERMISSION_CODE
                )
            } else openGallery()
        }
    }

    private fun checkCameraPermission() {
        if (ContextCompat.checkSelfPermission(
                this,
                android.Manifest.permission.CAMERA
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            ActivityCompat.requestPermissions(
                this,
                arrayOf(android.Manifest.permission.CAMERA),
                CAMERA_PERMISSION_CODE
            )
        } else openCamera()
    }

    /* ---------------- OPEN INTENTS ---------------- */

    private fun openGallery() {
        val intent = Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI)
        startActivityForResult(intent, PICK_IMAGE)
    }

    private fun openCamera() {
        val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
        startActivityForResult(intent, CAMERA_REQUEST)
    }

    /* ---------------- PERMISSION RESULT ---------------- */

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        if (grantResults.isEmpty() || grantResults[0] != PackageManager.PERMISSION_GRANTED) {
            Toast.makeText(this, "Permission required", Toast.LENGTH_SHORT).show()
            return
        }

        when (requestCode) {
            GALLERY_PERMISSION_CODE -> openGallery()
            CAMERA_PERMISSION_CODE -> openCamera()
        }
    }

    /* ---------------- ACTIVITY RESULT ---------------- */

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == Activity.RESULT_OK) {
            when (requestCode) {
                PICK_IMAGE -> {
                    val imageUri: Uri? = data?.data
                    profilePic.setImageURI(imageUri)
                }
                CAMERA_REQUEST -> {
                    val bitmap = data?.extras?.get("data") as Bitmap
                    profilePic.setImageBitmap(bitmap)
                }
            }
        }
    }
}
