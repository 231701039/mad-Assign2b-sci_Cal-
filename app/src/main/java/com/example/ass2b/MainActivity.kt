package com.example.ass2b

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var resultTextView: TextView
    private var currentInput = ""
    private var lastOperator = ""
    private var result = 0.0
    private var isNewOp = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultTextView = findViewById(R.id.resultTextView)

        val buttons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
            R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9, R.id.btnDot
        )

        for (id in buttons) {
            findViewById<Button>(id).setOnClickListener { onNumberClick((it as Button).text.toString()) }
        }

        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { onOperatorClick("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { onOperatorClick("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { onOperatorClick("/") }

        findViewById<Button>(R.id.btnSin).setOnClickListener { onScientificClick("sin") }
        findViewById<Button>(R.id.btnCos).setOnClickListener { onScientificClick("cos") }
        findViewById<Button>(R.id.btnTan).setOnClickListener { onScientificClick("tan") }
        findViewById<Button>(R.id.btnLog).setOnClickListener { onScientificClick("log") }

        findViewById<Button>(R.id.btnEqual).setOnClickListener { calculateResult() }
        findViewById<Button>(R.id.btnClear).setOnClickListener { clear() }
    }

    private fun onNumberClick(number: String) {
        if (isNewOp) {
            currentInput = ""
            isNewOp = false
        }
        currentInput += number
        resultTextView.text = currentInput
    }

    private fun onOperatorClick(operator: String) {
        if (currentInput.isNotEmpty()) {
            result = currentInput.toDouble()
            lastOperator = operator
            isNewOp = true
        }
    }

    private fun onScientificClick(op: String) {
        if (currentInput.isNotEmpty()) {
            val value = currentInput.toDouble()
            val res = when (op) {
                "sin" -> sin(Math.toRadians(value))
                "cos" -> cos(Math.toRadians(value))
                "tan" -> tan(Math.toRadians(value))
                "log" -> log10(value)
                else -> 0.0
            }
            currentInput = res.toString()
            resultTextView.text = currentInput
            isNewOp = true
        }
    }

    private fun calculateResult() {
        if (currentInput.isNotEmpty() && lastOperator.isNotEmpty()) {
            val secondValue = currentInput.toDouble()
            val finalRes = when (lastOperator) {
                "+" -> result + secondValue
                "-" -> result - secondValue
                "*" -> result * secondValue
                "/" -> result / secondValue
                else -> 0.0
            }
            resultTextView.text = finalRes.toString()
            currentInput = finalRes.toString()
            lastOperator = ""
            isNewOp = true
        }
    }

    private fun clear() {
        currentInput = ""
        lastOperator = ""
        result = 0.0
        resultTextView.text = "0"
        isNewOp = true
    }
}
