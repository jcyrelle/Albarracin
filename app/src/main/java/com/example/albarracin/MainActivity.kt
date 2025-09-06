package com.example.albarracin

import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.albarracin.ui.theme.AlbarracinTheme

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class Activity_Main : AppCompatActivity() {
    internal inner class MainActivity : AppCompatActivity() {
        private var number1EditText1: EditText? = null
        private var number2EditText2: EditText? = null
        private var resultTextView: TextView? = null
        private var add_button1: Button? = null
        private var subtract_button2: Button? = null
        private var multiply_button3: Button? = null
        private var divide_button4: Button? = null

        override fun onCreate(savedInstanceState: Bundle?) {
            super.onCreate(savedInstanceState)
            setContentView(R.layout.activity_calcu)
            setupUIComponents()
            setupButtonListeners()
        }

        private fun setupUIComponents() {
            number1EditText1 = findViewById<EditText?>(R.id.number1_edit_text)
            number2EditText2 = findViewById<EditText?>(R.id.number2_edit_text)
            resultTextView = findViewById<TextView?>(R.id.id_result_text_view)
            add_button1 = findViewById<Button?>(R.id.add_button1)
            subtract_button2 = findViewById<Button?>(R.id.subtract_button2)
            multiply_button3 = findViewById<Button?>(R.id.multiply_button3)
            divide_button4 = findViewById<Button?>(R.id.divide_button4)
        }

        private fun setupButtonListeners() {
            add_button1!!.setOnClickListener(object : View.OnClickListener {
                override fun onClick(v: View?) {
                    calculate('+')
                }
            })
            subtract_button2!!.setOnClickListener(object : View.OnClickListener {
                override fun onClick(v: View?) {
                    calculate('-')
                }
            })
            multiply_button3!!.setOnClickListener(object : View.OnClickListener {
                override fun onClick(v: View?) {
                    calculate('*')
                }
            })
            divide_button4!!.setOnClickListener(object : View.OnClickListener {
                override fun onClick(v: View?) {
                    calculate('/')
                }
            })
        }

        private fun calculate(operation: Char) {
            val num1 = number1EditText1!!.getText().toString().toDouble()
            val num2 = number2EditText2!!.getText().toString().toDouble()
            var result = 0.0

            when (operation) {
                '+' -> result = num1 + num2
                '-' -> result = num1 - num2
                '*' -> result = num1 * num2
                '/' -> result = num1 / num2
            }
            resultTextView!!.setText("Result: " + result)
        }

        private fun parseDouble(str: String?): Double {
            if (str == null || str.isEmpty()) {
                return 0.0
            }
            try {
                return str.toDouble()
            } catch (e: NumberFormatException) {
                return 0.0
            }
        }
    }
}