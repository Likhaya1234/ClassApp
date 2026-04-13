package com.example.classapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val edtInput = findViewById<EditText>(R.id.edtInput)
        val tvOutput = findViewById<TextView>(R.id.tvOutput)
        val btnEnter = findViewById<Button>(R.id.btnEnter)
        val btnReset = findViewById<Button>(R.id.btnReset)

        var groceries = arrayOf<String>()

        btnEnter.setOnClickListener {

            groceries += edtInput.text.toString()
            tvOutput.text = groceries.joinToString(separator = "\n")
            edtInput.setText("")

        }
        btnReset.setOnClickListener {
            groceries = arrayOf<String>()
            edtInput.setText("")
            tvOutput.text = "Grocery list"
        }
    }
}
