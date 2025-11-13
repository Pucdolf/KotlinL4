package com.example.hetnall4

import android.os.Bundle
import android.text.InputFilter
import android.text.Spanned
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

        // --- FILTR NA POPRAWNE LICZBY --- //
        val numberFilter = object : InputFilter {
            override fun filter(
                source: CharSequence?,
                start: Int,
                end: Int,
                dest: Spanned?,
                dstart: Int,
                dend: Int
            ): CharSequence? {
                val newText = dest.toString().substring(0, dstart) +
                        source.toString().substring(start, end) +
                        dest.toString().substring(dend)

                // pusty jest ok
                if (newText.isEmpty()) return null

                // tylko "-" → wciąż pozwalamy, bo użytkownik dopiero wpisuje
                if (newText == "-") return null

                // "." albo "-." → jeszcze niepoprawne, ale pozwalamy pisać dalej
                if (newText == "." || newText == "-.") return null

                // regex poprawnej liczby: -12.34, 0.5, -0.1, 5, -7
                val regex = Regex("^-?\\d*(\\.\\d*)?$")

                return if (regex.matches(newText)) null else ""
            }
        }

        // dodajemy ten filtr do wszystkich pól
        editReal1.filters = arrayOf(numberFilter)
        editImag1.filters = arrayOf(numberFilter)
        editReal2.filters = arrayOf(numberFilter)
        editImag2.filters = arrayOf(numberFilter)

        // --- FUNKCJA LICZENIA --- //
        fun calculate(op: String) {

            val fields = listOf(editReal1, editImag1, editReal2, editImag2)
            for (f in fields) {
                val t = f.text.toString()
                if (t.isBlank() || t == "-" || t == "." || t == "-.") {
                    Toast.makeText(this, "Wpisz poprawne liczby!", Toast.LENGTH_SHORT).show()
                    return
                }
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
