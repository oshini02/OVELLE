package com.example.beautystore

import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class PaymentCompleteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_payment_complete)

        val btnPaymentComplete: Button = findViewById(R.id.btnPaymentComplete)

        btnPaymentComplete.setOnClickListener {
            Toast.makeText(this, "Payment process finished!", Toast.LENGTH_LONG).show()
            finish() // return back
        }
    }
}
