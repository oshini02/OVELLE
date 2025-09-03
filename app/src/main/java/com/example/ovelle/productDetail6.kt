package com.example.ovelle

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast

class ProductDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        val backBtn: ImageView = findViewById(R.id.btnBack)
        val addToCart: Button = findViewById(R.id.btnAddToCart)

        backBtn.setOnClickListener {
            finish() // navigate back
        }

        addToCart.setOnClickListener {
            Toast.makeText(this, "Added to Cart", Toast.LENGTH_SHORT).show()
        }
    }
}

