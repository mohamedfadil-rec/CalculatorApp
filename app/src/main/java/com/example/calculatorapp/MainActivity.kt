package com.example.calculatorapp

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    private var result: TextView? = null
    private var current: String = ""
    private var operator: String = ""
    private var firstNumber: Double = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        result = findViewById(R.id.result)

        setNumberClick(R.id.button0, "0")
        setNumberClick(R.id.button1, "1")
        setNumberClick(R.id.button2, "2")
        setNumberClick(R.id.button3, "3")
        setNumberClick(R.id.button4, "4")
        setNumberClick(R.id.button5, "5")
        setNumberClick(R.id.button6, "6")
        setNumberClick(R.id.button7, "7")
        setNumberClick(R.id.button8, "8")
        setNumberClick(R.id.button9, "9")

        findViewById<View>(R.id.add).setOnClickListener { setOperator("+") }
        findViewById<View>(R.id.sub).setOnClickListener { setOperator("-") }
        findViewById<View>(R.id.mul).setOnClickListener { setOperator("*") }
        findViewById<View>(R.id.div).setOnClickListener { setOperator("/") }

        findViewById<View>(R.id.equal).setOnClickListener { calculate() }
        findViewById<View>(R.id.clear).setOnClickListener { clear() }
    }

    private fun setNumberClick(id: Int, number: String) {
        findViewById<View>(id)?.setOnClickListener {
            current += number
            result?.text = current
        }
    }

    private fun setOperator(op: String) {
        if (current.isNotEmpty()) {
            firstNumber = current.toDouble()
            operator = op
            current = ""
        }
    }

    private fun calculate() {
        if (current.isNotEmpty() && operator.isNotEmpty()) {
            val secondNumber = current.toDouble()
            var res = 0.0

            when (operator) {
                "+" -> res = firstNumber + secondNumber
                "-" -> res = firstNumber - secondNumber
                "*" -> res = firstNumber * secondNumber
                "/" -> res = if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
            }

            result?.text = res.toString()
            current = res.toString()
            operator = ""
        }
    }

    private fun clear() {
        current = ""
        operator = ""
        firstNumber = 0.0
        result?.text = "0"
    }
}
