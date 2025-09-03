package com.example.ovelle

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class SerumsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_serums)

        val backBtn: TextView = findViewById(R.id.tvBack)
        backBtn.setOnClickListener {
            finish() // Go back to Home
        }

        // Example: cart icon click
        val cartIcon: ImageView = findViewById(R.id.cartIcon)
        cartIcon.setOnClickListener {
            // Navigate to Cart screen
            // startActivity(Intent(this, CartActivity::class.java))
        }
    }
}
