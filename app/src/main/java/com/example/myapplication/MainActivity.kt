package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        val normalize = Normalize()

        val editText = findViewById<EditText>(R.id.editTextText)
        val buttonNormalize = findViewById<Button>(R.id.buttonNormalize)
        val textView = findViewById<TextView>(R.id.textView)

        buttonNormalize.setOnClickListener {
            val size = editText.text.toString().toIntOrNull() ?: 10
            val currentList = normalize.generateList(size)
            val (max, normalized) = normalize.normalizeByMaxElement(currentList)

            val output =
                if (max == 0) {
                    "Исходный список: $currentList\nНормализация невозможна (max = 0)"
                } else {
                    val normalizedList = normalized.joinToString(", ") {
                        String.format("%.2f", it)
                    }
                    "Исходный список: $currentList\nНормализованный список (max=$max): [$normalizedList]"
                }
            textView.text = output
        }
    }
}
