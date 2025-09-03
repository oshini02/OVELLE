package com.example.beautystore

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_about)

        val ivBack: ImageView = findViewById(R.id.ivBack)

        ivBack.setOnClickListener {
            finish() // go back
        }
    }
}
