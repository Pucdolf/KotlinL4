package com.example.hetnall4

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val b = findViewById<Button>(R.id.b)
        b.setOnClickListener {

            val p = findViewById<EditText>(R.id.p)
            Toast.makeText(applicationContext, "hello ${p.text}", Toast.LENGTH_SHORT)
                .show()
        }

    }
}