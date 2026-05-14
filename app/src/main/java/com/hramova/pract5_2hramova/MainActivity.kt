package com.hramova.pract5_2hramova

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView: TextView = findViewById(R.id.textView)
        val buttonIncrease: Button = findViewById(R.id.buttonIncrease)
        val buttonDecrease: Button = findViewById(R.id.buttonDecrease)

        var currentSize = 24f

        buttonIncrease.setOnClickListener {
            if (currentSize < 60f) {
                currentSize += 4f
                textView.textSize = currentSize
            }
        }

        buttonDecrease.setOnClickListener {
            if (currentSize > 12f) {
                currentSize -= 4f
                textView.textSize = currentSize
            }
        }
    }
}