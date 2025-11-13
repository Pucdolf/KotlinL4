package com.example.hetnall4

import android.os.Bundle
import android.widget.*
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val editReal1 = findViewById<EditText>(R.id.editReal1)
        val editImag1 = findViewById<EditText>(R.id.editImag1)
        val editReal2 = findViewById<EditText>(R.id.editReal2)
        val editImag2 = findViewById<EditText>(R.id.editImag2)


        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSub = findViewById<Button>(R.id.btnSub)

        // wspólna funkcja liczenia
        fun calculate(op: String) {

            if (editReal1.text.isBlank() || editImag1.text.isBlank()
                || editReal2.text.isBlank() || editImag2.text.isBlank()
            ) {
                Toast.makeText(this, "Uzupełnij wszystkie pola!", Toast.LENGTH_SHORT).show()
                return
            }

            val a = editReal1.text.toString().toDouble()
            val b = editImag1.text.toString().toDouble()
            val c = editReal2.text.toString().toDouble()
            val d = editImag2.text.toString().toDouble()

            val real: Double
            val imag: Double

            when (op) {
                "+" -> {
                    real = a + c
                    imag = b + d
                }
                "-" -> {
                    real = a - c
                    imag = b - d
                }
                else -> return
            }

            val sign = if (imag >= 0) "+" else "-"
            val imagAbs = kotlin.math.abs(imag)

            Toast.makeText(
                this,
                "Wynik: $real $sign ${imagAbs}i",
                Toast.LENGTH_LONG
            ).show()
        }

        // kliknięcia
        btnAdd.setOnClickListener { calculate("+") }
        btnSub.setOnClickListener { calculate("-") }
    }
}
