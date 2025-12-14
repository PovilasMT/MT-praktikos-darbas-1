package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val textView = findViewById<TextView>(R.id.tvText)
        val button = findViewById<Button>(R.id.btnShowText)
        val secondButton = findViewById<Button>(R.id.btnSecond)

        button.setOnClickListener {
            textView.text = "Hello World!"
        }

        secondButton.setOnClickListener {
            textView.text = "Paspaustas antras mygtukas"
        }
    }

}
