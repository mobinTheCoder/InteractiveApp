package com.example.sampleproject

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editText = findViewById<EditText>(R.id.myEditText)
        val button = findViewById<Button>(R.id.myButton)

        button.setOnClickListener {
            val inputText = editText.text.toString()
            if (inputText.isNotEmpty()) {
                Toast.makeText(this, inputText, Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please type something!", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
