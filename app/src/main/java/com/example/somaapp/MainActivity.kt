package com.example.somaapp

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        @SuppressLint("MissingInflatedId")
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val edt_num1 = findViewById<android.widget.EditText>(R.id.edt_num1)
        val edt_num2 = findViewById<android.widget.EditText>(R.id.edt_num2)
        val btn_add = findViewById<android.widget.Button>(R.id.btn_calc)
        val btn_sub = findViewById<android.widget.Button>(R.id.btn_sub)
        val btn_mult = findViewById<android.widget.Button>(R.id.btn_mult)
        val btn_div = findViewById<android.widget.Button>(R.id.btn_div)
        val txt_result = findViewById<android.widget.TextView>(R.id.txv_resultado)
        btn_add.setOnClickListener {
            val num1 = edt_num1.text.toString().toIntOrNull()
            val num2 = edt_num2.text.toString().toIntOrNull()
            if (num1 != null && num2 != null) {
                val result = num1 + num2
                txt_result.text = "Resultado: $result"
            } else {
                txt_result.text = "Por favor, insira números válidos."
            }
        }
        btn_sub.setOnClickListener {
            val num1 = edt_num1.text.toString().toIntOrNull()
            val num2 = edt_num2.text.toString().toIntOrNull()
            if (num1 != null && num2 != null) {
                val result = num1 - num2
                txt_result.text = "Resultado: $result"
            } else {
                txt_result.text = "Por favor, insira números válidos."
            }
        }
        btn_mult.setOnClickListener {
            val num1 = edt_num1.text.toString().toIntOrNull()
            val num2 = edt_num2.text.toString().toIntOrNull()
            if (num1 != null && num2 != null) {
                val result = num1 * num2
                txt_result.text = "Resultado: $result"
            } else {
                txt_result.text = "Por favor, insira números válidos."
            }
        }
        btn_div.setOnClickListener {
            val num1 = edt_num1.text.toString().toIntOrNull()
            val num2 = edt_num2.text.toString().toIntOrNull()
            if (num1 != null && num2 != null) {
                if (num2 != 0) {
                    val result = num1 / num2
                    txt_result.text = "Resultado: $result"
                } else {
                    txt_result.text = "Divisão por zero não é permitida."
                }
            } else {
                txt_result.text = "Por favor, insira números válidos."
            }
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets


        }
    }
}