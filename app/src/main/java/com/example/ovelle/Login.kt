package com.example.ovelle

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_signup) // make sure the XML file is named activity_signup.xml

        val signupButton: Button = findViewById(R.id.button)
        val backButton: ImageButton = findViewById(R.id.imageButton)

        // ✅ SignUp button -> Home4i
        signupButton.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }

        // ✅ Back button -> Logo
        backButton.setOnClickListener {
            val intent = Intent(this, Logo::class.java)
            startActivity(intent)
            finish() // closes current Signup activity so back won’t return here
        }
    }
}

