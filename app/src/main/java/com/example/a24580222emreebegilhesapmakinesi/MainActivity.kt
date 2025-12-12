package com.example.a24580222emreebegilhesapmakinesi

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etNumber1 = findViewById<EditText>(R.id.etNumber1)
        val etNumber2 = findViewById<EditText>(R.id.etNumber2)
        val btnAdd = findViewById<Button>(R.id.btnAdd)
        val btnSubtract = findViewById<Button>(R.id.btnSubtract)
        val btnMultiply = findViewById<Button>(R.id.btnMultiply)
        val btnDivide = findViewById<Button>(R.id.btnDivide)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        fun getNumbers(): Pair<Double?, Double?> {
            val text1 = etNumber1.text.toString()
            val text2 = etNumber2.text.toString()

            val n1 = text1.toDoubleOrNull()
            val n2 = text2.toDoubleOrNull()

            if (n1 == null || n2 == null) {
                Toast.makeText(this, "Lütfen iki sayıyı da girin", Toast.LENGTH_SHORT).show()
            }

            return Pair(n1, n2)
        }

        btnAdd.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                tvResult.text = (n1 + n2).toString()
            }
        }

        btnSubtract.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                tvResult.text = (n1 - n2).toString()
            }
        }

        btnMultiply.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                tvResult.text = (n1 * n2).toString()
            }
        }

        btnDivide.setOnClickListener {
            val (n1, n2) = getNumbers()
            if (n1 != null && n2 != null) {
                if (n2 == 0.0) {
                    Toast.makeText(this, "0'a bölünmez", Toast.LENGTH_SHORT).show()
                } else {
                    tvResult.text = (n1 / n2).toString()
                }
            }
        }
    }
}