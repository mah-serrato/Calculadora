package com.example.mykotlinapp

import android.annotation.SuppressLint
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity(), View.OnClickListener {

    lateinit var btnAdd: Button
    lateinit var btnSub: Button
    lateinit var btnMultiply: Button
    lateinit var btnDivision: Button
    lateinit var btnFactorial: Button
    lateinit var btnClear: Button
    lateinit var etA: EditText
    lateinit var etB: EditText
    lateinit var resultTv: TextView

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Botões de operação
        btnAdd = findViewById(R.id.btn_add)
        btnSub = findViewById(R.id.btn_subtraction)
        btnMultiply = findViewById(R.id.btn_multiplication)
        btnDivision = findViewById(R.id.btn_division)
        btnFactorial = findViewById(R.id.btn_factorial) // alterado
        btnClear = findViewById(R.id.btn_clear)

        // Inputs e resultado
        etA = findViewById(R.id.et_a)
        etB = findViewById(R.id.et_b)
        resultTv = findViewById(R.id.result_tv)

        // Listeners
        btnAdd.setOnClickListener(this)
        btnSub.setOnClickListener(this)
        btnMultiply.setOnClickListener(this)
        btnDivision.setOnClickListener(this)
        btnFactorial.setOnClickListener(this)
        btnClear.setOnClickListener(this)
    }

    override fun onClick(v: View?) {
        when (v?.id) {
            R.id.btn_clear -> {
                etA.text.clear()
                etB.text.clear()
                resultTv.text = ""
                return
            }
        }

        val a = etA.text.toString().toDoubleOrNull()
        val b = etB.text.toString().toDoubleOrNull()

        // Caso especial: fatorial só usa 'a'
        if (v?.id == R.id.btn_factorial) {
            if (a == null) {
                resultTv.text = "Por favor, insira um número válido"
                return
            }
            if (a < 0) {
                resultTv.text = "Erro: não existe fatorial de número negativo"
                return
            }

            val result = factorial(a.toInt())
            resultTv.text = "Fatorial de ${a.toInt()} é: $result"
            return
        }

        if (a == null || b == null) {
            resultTv.text = "Por favor, insira números válidos"
            return
        }

        val result = when (v?.id) {
            R.id.btn_add -> a + b
            R.id.btn_subtraction -> a - b
            R.id.btn_multiplication -> a * b
            R.id.btn_division -> {
                if (b == 0.0) {
                    resultTv.text = "Erro: Divisão por zero"
                    return
                } else {
                    a / b
                }
            }
            else -> 0.0
        }

        resultTv.text = "Resultado é: $result"
    }

    private fun factorial(n: Int): Long {
        var result = 1L
        for (i in 1..n) {
            result *= i
        }
        return result
    }
}
