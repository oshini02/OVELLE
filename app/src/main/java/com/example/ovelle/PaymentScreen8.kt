package com.example.ovelle

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class PaymentActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment)

        val btnPlaceOrder: Button = findViewById(R.id.btnPlaceOrder)
        btnPlaceOrder.setOnClickListener {
            val intent = Intent(this, AboutActivity::class.java) // After payment -> About
            startActivity(intent)
        }
    }
}
