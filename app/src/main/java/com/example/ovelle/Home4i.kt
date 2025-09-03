package com.example.ovelle

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.drawerlayout.widget.DrawerLayout

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home4i)

        val drawerLayout: DrawerLayout = findViewById(R.id.drawerLayout)
        val menuBtn: ImageView = findViewById(R.id.menuBtn)
        val btnSerums: Button = findViewById(R.id.btnSerums)
        val btnMoisturizers: Button = findViewById(R.id.btnMoisturizers)

        menuBtn.setOnClickListener {
            drawerLayout.open()
        }

        btnSerums.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java)
            intent.putExtra("category", "Serums")
            startActivity(intent)
        }

        btnMoisturizers.setOnClickListener {
            val intent = Intent(this, ProductListActivity::class.java)
            intent.putExtra("category", "Moisturizers")
            startActivity(intent)
        }
    }
}
