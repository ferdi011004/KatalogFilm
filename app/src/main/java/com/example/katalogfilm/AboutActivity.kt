package com.example.katalogfilm

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class AboutActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        //Layout Content
        setContentView(R.layout.activity_about)

        // Tombol Cancel
        val tvCancel = findViewById<TextView>(R.id.tvCancel)
        tvCancel.setOnClickListener {
            finish()
        }
    }
}
