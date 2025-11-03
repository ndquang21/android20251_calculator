package com.example.mobileweek7

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var tvDisplay: TextView
    private var currentNumber = ""
    private var operator = ""
    private var firstNumber = 0
    private var resultCalculated = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvDisplay = findViewById(R.id.tvDisplay)

        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9
        )

        // Xử lý các nút số
        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener {
                if (resultCalculated) {
                    currentNumber = ""
                    resultCalculated = false
                }
                currentNumber += (it as Button).text
                tvDisplay.text = currentNumber
            }
        }

        // Các nút phép toán
        findViewById<Button>(R.id.btnAdd).setOnClickListener { setOperator("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { setOperator("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { setOperator("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { setOperator("/") }

        // Nút bằng
        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculateResult() }

        // Nút C (clear toàn bộ)
        findViewById<Button>(R.id.btnC).setOnClickListener {
            tvDisplay.text = "0"
            currentNumber = ""
            operator = ""
            firstNumber = 0
        }

        // Nút CE (xóa toán hạng hiện tại)
        findViewById<Button>(R.id.btnCE).setOnClickListener {
            currentNumber = ""
            tvDisplay.text = "0"
        }

        // Nút BS (xóa 1 chữ số)
        findViewById<Button>(R.id.btnBS).setOnClickListener {
            if (currentNumber.isNotEmpty()) {
                currentNumber = currentNumber.dropLast(1)
                tvDisplay.text = if (currentNumber.isEmpty()) "0" else currentNumber
            }
        }

        // Nút đổi dấu
        findViewById<Button>(R.id.btnSign).setOnClickListener {
            if (currentNumber.isNotEmpty()) {
                if (currentNumber.startsWith("-")) {
                    currentNumber = currentNumber.substring(1)
                } else {
                    currentNumber = "-$currentNumber"
                }
                tvDisplay.text = currentNumber
            }
        }
    }

    private fun setOperator(op: String) {
        if (currentNumber.isEmpty()) return
        firstNumber = currentNumber.toInt()
        operator = op
        currentNumber = ""
    }

    private fun calculateResult() {
        if (currentNumber.isEmpty() || operator.isEmpty()) return
        val secondNumber = currentNumber.toInt()
        val result = when (operator) {
            "+" -> firstNumber + secondNumber
            "-" -> firstNumber - secondNumber
            "*" -> firstNumber * secondNumber
            "/" -> if (secondNumber != 0) firstNumber / secondNumber else 0
            else -> 0
        }
        tvDisplay.text = result.toString()
        currentNumber = result.toString()
        operator = ""
        resultCalculated = true
    }
}
