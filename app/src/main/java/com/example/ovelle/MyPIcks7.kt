package com.example.ovelle

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class CartActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cart)

        val backBtn: ImageView = findViewById(R.id.btnBack)
        val checkoutBtn: Button = findViewById(R.id.btnCheckout)
        val continueShopping: TextView = findViewById(R.id.btnContinueShopping)

        backBtn.setOnClickListener {
            finish()
        }

        checkoutBtn.setOnClickListener {
            Toast.makeText(this, "Proceeding to Checkout", Toast.LENGTH_SHORT).show()
        }

        continueShopping.setOnClickListener {
            Toast.makeText(this, "Back to Shopping", Toast.LENGTH_SHORT).show()
            finish()
        }
    }
}
