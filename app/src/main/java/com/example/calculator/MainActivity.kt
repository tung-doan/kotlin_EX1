package com.example.calculator

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var tvResult: TextView
    private var currentInput = "0"
    private var operator = ""
    private var firstOperand = 0.0
    private var isNewInput = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.main_activity)

        tvResult = findViewById(R.id.tvResult)

        // Gán sự kiện cho các nút số
        val numberButtons = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
            R.id.btn8, R.id.btn9
        )
        for (id in numberButtons) {
            findViewById<Button>(id).setOnClickListener { onNumberClick(it as Button) }
        }

        // Gán sự kiện cho các phép toán
        findViewById<Button>(R.id.btnAdd).setOnClickListener { onOperatorClick(it as Button) }
        findViewById<Button>(R.id.btnSub).setOnClickListener { onOperatorClick(it as Button) }
        findViewById<Button>(R.id.btnMul).setOnClickListener { onOperatorClick(it as Button) }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { onOperatorClick(it as Button) }

        // Gán sự kiện cho các nút chức năng
        findViewById<Button>(R.id.btnEqual).setOnClickListener { onEqualClick() }
        findViewById<Button>(R.id.btnC).setOnClickListener { onClearAll() }
        findViewById<Button>(R.id.btnCE).setOnClickListener { onClearEntry() }
        findViewById<Button>(R.id.btnBS).setOnClickListener { onBackspace() }

        // Nút đổi dấu và dấu thập phân
        findViewById<Button>(R.id.btnPlusMinus).setOnClickListener { onPlusMinus() }
        findViewById<Button>(R.id.btnDot).setOnClickListener { onDotClick() }
    }

    // Khi nhấn nút số
    private fun onNumberClick(button: Button) {
        val value = button.text.toString()
        if (isNewInput || currentInput == "0") {
            currentInput = value
            isNewInput = false
        } else {
            currentInput += value
        }
        tvResult.text = currentInput
    }

    // Khi nhấn dấu phép toán
    private fun onOperatorClick(button: Button) {
        operator = button.text.toString()
        firstOperand = currentInput.toDoubleOrNull() ?: 0.0
        isNewInput = true
    }

    // Khi nhấn "="
    private fun onEqualClick() {
        val secondOperand = currentInput.toDoubleOrNull() ?: 0.0
        var result = 0.0

        when (operator) {
            "+" -> result = firstOperand + secondOperand
            "-" -> result = firstOperand - secondOperand
            "x", "*" -> result = firstOperand * secondOperand
            "/" -> {
                if (secondOperand != 0.0) result = firstOperand / secondOperand
                else {
                    tvResult.text = "Error"
                    resetAfterError()
                    return
                }
            }
        }

        // Hiển thị kết quả: nếu là số nguyên thì không có .0
        tvResult.text = if (result % 1 == 0.0) result.toInt().toString() else result.toString()
        currentInput = result.toString()
        operator = ""
        isNewInput = true
    }

    // Nút xóa 1 chữ số (Backspace)
    private fun onBackspace() {
        if (currentInput.isNotEmpty()) {
            currentInput = currentInput.dropLast(1)
        }
        if (currentInput.isEmpty() || currentInput == "-") currentInput = "0"
        tvResult.text = currentInput
    }

    // Nút CE: xóa giá trị đang nhập
    private fun onClearEntry() {
        currentInput = "0"
        tvResult.text = "0"
    }

    // Nút C: xóa toàn bộ phép toán
    private fun onClearAll() {
        currentInput = "0"
        operator = ""
        firstOperand = 0.0
        isNewInput = true
        tvResult.text = "0"
    }

    // Nút ±: đổi dấu số hiện tại
    private fun onPlusMinus() {
        if (currentInput != "0" && currentInput != "Error") {
            currentInput = if (currentInput.startsWith("-")) {
                currentInput.drop(1)
            } else {
                "-$currentInput"
            }
            tvResult.text = currentInput
        }
    }

    // Nút . : thêm dấu thập phân
    private fun onDotClick() {
        if (isNewInput) {
            currentInput = "0."
            isNewInput = false
        } else if (!currentInput.contains(".")) {
            currentInput += "."
        }
        tvResult.text = currentInput
    }

    // Reset lại sau khi lỗi (vd chia 0)
    private fun resetAfterError() {
        currentInput = "0"
        operator = ""
        firstOperand = 0.0
        isNewInput = true
    }
}
